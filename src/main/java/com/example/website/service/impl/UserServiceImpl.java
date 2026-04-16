package com.example.website.service.impl;

import com.example.website.dao.UserDao;
import com.example.website.dao.impl.UserDaoImpl;
import com.example.website.entity.Feedback;
import com.example.website.entity.User;
import com.example.website.service.UserService;

import java.util.List;

public class UserServiceImpl implements UserService {

    private UserDao userDao = new UserDaoImpl();

    @Override
    public User login(String account, String password) {
        return userDao.login(account,password);
    }

    @Override
    public void register(User user) {
        userDao.register(user);
    }

    @Override
    public boolean change(User user) {
        return userDao.change(user);
    }
    @Override
    public List<User> show(){
        return userDao.show();
    }
    @Override
    public void delete(String account){
        userDao.delete(account);
    }

}
