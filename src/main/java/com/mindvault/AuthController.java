package com.mindvault;

import java.util.HashMap;
import java.util.Map;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

/*
* 注册接口
* */
@RestController
public class AuthController {

    @Autowired
    private UserMapper userMapper;

    // 密码加密器：BCrypt 单向加密算法
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    @Autowired
    private JwtUtil jwtUtil;

    //接口1：用户注册
    @PostMapping("/auth/register")
    public Result<String> register(@RequestBody User user){
        //1.基本判空
        if(user.getUsername() == null || user.getUsername().isBlank()
                || user.getPassword() == null || user.getPassword().isBlank()){
            return Result.error(400,"用户名和密码不能为空");
        }
        //自己加的 限制密码长度
        if (user.getPassword().length() < 6){
            return Result.error(400,"密码长度不能少于6位");
        }
        // 2.查数据库，看用户名是不是已经被注册
        QueryWrapper<User> wrapper = new QueryWrapper<>();
        wrapper.eq("username",user.getUsername());
        if (userMapper.selectCount(wrapper) > 0){
            return Result.error(400,"该用户名已经被注册");
        }
        //3.把明文密码加密再入库，防止数据库泄露后密码直接暴露

        user.setId(null);
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userMapper.insert(user);
        return Result.success("注册成功");


    }

    //接口2: 用户登录并签发 JWT Token
    @PostMapping("/auth/login")
    public Result login(@RequestBody User request){
        //1.基本判空
        if(request.getUsername() == null || request.getUsername().isBlank()
        || request.getPassword() == null || request.getPassword().isBlank()){
            return Result.error(400,"用户名和密码不能为空");
        }
        //2. 按用户名查出数据库里的用户记录
        QueryWrapper<User> wrapper = new QueryWrapper<>();
        wrapper.eq("username",request.getUsername());
        User user = userMapper.selectOne(wrapper);

        // 3. 核对用户是否存在、密码是否匹配
        if(user == null || !passwordEncoder.matches(request.getPassword(),user.getPassword())){
            return Result.error(400,"用户名或者密码错误");
        }
        // 4. 登录成功，签发 JWT Token
        String token = jwtUtil.generateToken(user.getId(), user.getUsername());

        // 5. 组装返回结果（注意：绝不把 password 返回给前端）
        Map<String,Object> data = new HashMap<>();
        data.put("token",token);
        data.put("userId",user.getId());
        data.put("username",user.getUsername());
        return Result.success(data);

    }



}
