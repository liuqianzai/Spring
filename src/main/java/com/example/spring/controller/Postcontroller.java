package com.example.spring.controller;

import com.example.spring.entity.User;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class Postcontroller {
    //post请求
    @PostMapping("/Ulogin")
    public  String Ulogin(String name,String pwd)
    {
        System.out.println(name);
        System.out.println(pwd);
        return ("用户登录");
    }
    @PostMapping("/Ulogin1")
    public  String Ulogin1(User user)
    {
        System.out.println(user.getName());
        System.out.println(user.getAge());
        System.out.println(user.getBirthday());
        return ("用户登录");
    }
    @PostMapping("/Ulogin2")
    public  String Ulogin2(@RequestBody User user)
    {
        System.out.println(user.getName());
        System.out.println(user.getAge());
        System.out.println(user.getBirthday());
        return ("用户登录");
    }

}
