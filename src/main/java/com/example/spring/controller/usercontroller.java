package com.example.spring.controller;

import com.example.spring.entity.User;
import com.example.spring.mapper.usermapper;
import com.example.spring.utils.Result;
import com.example.spring.utils.jwtutil;
import org.apache.ibatis.annotations.Select;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.List;
@CrossOrigin
@RestController
public class usercontroller {
    @Autowired
    private usermapper usermapper;

    @GetMapping("/getuser") //查询用户
    public List<User> getuser(@RequestParam int id)//接收前端穿的数据 id
    {
        List<User> list=usermapper.getuser(id);//调用接口中的方法
        System.out.println(list);
        return list;
    }

    @PostMapping("/adduser")
    public String adduser(User user)
    {
        int result = usermapper.adduser(user);
        return "成功插入了"+result+"条";
    }

    @PostMapping("/userlogin")
    public Result userlogin(@RequestBody User user)
    {
        String token= jwtutil.generateToken(user.getName());
        System.out.println(user.getName());
        return Result.success().data("token",token);//其实就是分步填充结果类的各个属性
    }

    @GetMapping("/userinfo")
    public User userinfo(HttpServletRequest request)
    {
        String token=request.getHeader("Authorization");
        if (token != null && token.startsWith("Bearer ")) {
            token = token.substring(7).trim(); // 去除前缀后，再trim()避免多余空格
        } else {
            System.out.println(Result.error().getMessage());
        }
        String name=jwtutil.getClaimsByToken(token).getSubject();
        System.out.println(name);
        return usermapper.getuserbyname(name);
    }
}
