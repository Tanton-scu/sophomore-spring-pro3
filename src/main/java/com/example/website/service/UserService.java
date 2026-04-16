package com.example.website.service;

import com.example.website.entity.Feedback;
import com.example.website.entity.User;
import java.util.List;

public interface UserService {

    User login(String account,String password);//登录账号
    void register(User user);//注册账号
    boolean change(User user);//修改信息
    List<User> show();//查看所有用户
    void delete(String account);//删除用户
}
