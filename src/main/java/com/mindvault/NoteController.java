package com.mindvault;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class NoteController {

    @Autowired
    private NoteMapper noteMapper;

    /*
     * 创建好Note类之后，把列表存的东西从String换成Note对象
     *
     * */
    //现在列表里面存的是一个个完整的Note对象
    ArrayList<Note> notes = new ArrayList<>();

    //用一个普通的整数，每存一条笔记就加1，当他的编号
    int nextId = 1;

    //接口1：新增笔记，自动绑定当前登录用户的 id（不信任前端传来的 userId）
    @PostMapping("/notes")
    public Note addNote(@RequestBody Note note,HttpServletRequest request) {
        Long currenUserId = (Long) request.getAttribute("userId");
        note.setId(null);
        note.setUserId(currenUserId);
        noteMapper.insert(note);
        return note;
    }

    //接口2：只查出当前登录用户自己的笔记
    @GetMapping("/notes")
    public List<Note> listNotes(HttpServletRequest request) {
        Long currenUserId = (Long) request.getAttribute("userId");
        QueryWrapper<Note> wrapper = new QueryWrapper<>();
        wrapper.eq("user_id",currenUserId);
        return noteMapper.selectList(wrapper);
    }

    //接口3：按照id查询单条笔记
    @GetMapping("/notes/get")
    public Note getNote(Long id) {

        return noteMapper.selectById(id);
    }

    // 接口4： 按照id删除单条笔记
    @DeleteMapping("/notes/delete")
    public String deleteNote(Long id,HttpServletRequest request) {
        Long currentUserId = (Long) request.getAttribute("userId");
        Note note = noteMapper.selectById(id);
        if(note == null || !currentUserId.equals(note.getUserId())){
            return "找不到这条笔记或无权删除";
        }
        int rows = noteMapper.deleteById(id);
        if (rows > 0) {
            return "删除成功";
        } else {
            return "找不到这条笔记，删除失败！";
        }
    }


    //接口5：修改笔记
    @PutMapping("/notes/update")
    public String updateNote(@RequestBody Note newNote) {
        int rows = noteMapper.updateById(newNote);
        if (rows > 0) {
            return "修改成功";
        } else {
            return "找不到这条笔记,修改失败";
        }
    }
    // 接口 6：分页查询 + 按标题关键词动态筛选（按最新顺序排）
    @GetMapping("/notes/page")
    public Page<Note> pageNotes(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "2") int size,
            Long userId,
            String keyword
    ) {
        QueryWrapper<Note> wrapper = new QueryWrapper<>();

        // 只有传了关键词，才拼上模糊查询条件（动态筛选）
        if (keyword != null && !keyword.isBlank()) {
            wrapper.like("title", keyword);
        }

        if(userId != null){
            wrapper.eq("user_id",userId);
        }

        // 按 id 从大到小排，最新写的笔记排在最前面
        wrapper.orderByDesc("id");

        Page<Note> pageParam = new Page<>(page, size);
        return noteMapper.selectPage(pageParam, wrapper);
    }

    // 接口 7：按标签名查笔记（多表联查）
    @GetMapping("/notes/by-tag")
    public List<Note> listNotesByTag(String tagName) {
        return noteMapper.findNotesByTag(tagName);
    }


}