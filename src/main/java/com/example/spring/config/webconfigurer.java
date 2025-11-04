package com.example.spring.config;

import com.example.spring.interceptor.LoginInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.objenesis.instantiator.basic.NewInstanceInstantiator;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class webconfigurer implements WebMvcConfigurer {
    public void addInterceptors(InterceptorRegistry registry)
    {
        //禁止访问/user下所有路径
        registry.addInterceptor(new LoginInterceptor()).addPathPatterns("/hello/**");
    }
}
