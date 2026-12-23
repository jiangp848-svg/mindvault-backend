package com.mindvault;

/*
* 指定安检门去拦截哪些路径
* */

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Autowired
    private AuthInterceptor authInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        // 只拦截 /notes 开头的业务接口；/auth/login 和 /auth/register 不在里面，保持放行
        registry.addInterceptor(authInterceptor)
                .addPathPatterns("/notes", "/notes/**");
    }
}