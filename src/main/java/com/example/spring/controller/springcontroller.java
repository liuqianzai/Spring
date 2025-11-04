package com.example.spring.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class springcontroller {

    @GetMapping("/hello")
//    localhost:8080/hello
//    前端不需要传递参数，只需要get以下就行
    public String printHello(){
        return "你好wd";
    }
    @GetMapping("/helloUser")
    //    localhost:8080/helloUser?username=zhangsan
    //    前端需要传递用户参数（姓名），只需要通过？传递。
    //    后端使用只需要在函数中包含  同名   的形参
    public String hellouser(String username){
        return "你好"+username;

    }
    @GetMapping("/helloUser1")
    //    localhost:8080/helloUser1?username=zhangsan&password=123456
    //    传递多个参数通过 & 连接
    public String hellouser1(String username,String password){
        System.out.println(password);
        return "你好"+username;

    }
    @GetMapping("/helloUser2")
    //    localhost:8080/helloUser1?username=zhangsan&pwd=123456
    //
    public String hellouser2(String username,@RequestParam(value = "pwd",required = false) String password){
        System.out.println(password);
        return "你好"+username;

    }



}
