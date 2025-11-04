package com.example.spring.mapper;

import com.example.spring.entity.User;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;
@Mapper
public interface usermapper {
    @Select("select * from user where id=#{id}")
    public List<User> getuser(int id);
    @Insert("insert into user(id,name,age,birthday) values (#{id},#{name},#{age},#{birthday}) ")
    public int adduser(User user);//int 表示成功插入了几条
    @Select("select * from user where name=#{name}")
    public User getuserbyname(String name);

}
