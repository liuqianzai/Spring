package com.example.spring.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import java.io.File;
import java.io.IOException;

@RestController
public class FileUploadController {
    @PostMapping("/upload")
    public String upload(String nickname, MultipartFile photo, HttpServletRequest request) throws IOException
    {
        System.out.println("nickname");
        //获取文件名称
        System.out.println(photo.getOriginalFilename());
        //获取文件类型
        System.out.println(photo.getContentType());
        //获取服务器地址
        String path = request.getServletContext().getRealPath("/upload/");
        System.out.println(path);
        //调用自定义的存取函数
        saveFile(photo,path);
        return "上传成功";
    }
    public void saveFile(MultipartFile photo,String path)throws IOException
    {
        //判断存储的目录是否存在，不存在就创建
        File dir = new File(path);
        if (!dir.exists())
        {
            dir.mkdir();
        }
        File file=new File(path+photo.getOriginalFilename());
        photo.transferTo(file);

    }



}
