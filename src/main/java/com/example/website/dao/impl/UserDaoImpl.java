package com.example.website.dao.impl;

import com.example.website.dao.UserDao;
import com.example.website.entity.Feedback;
import com.example.website.entity.User;
import com.example.website.entity.Whole;
import com.example.website.utils.C3P0Util;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class UserDaoImpl implements UserDao{
    private final static String LOGIN = "select * from user where account = ? and password = ?";
    private final static String REGISTER = "insert into user values(?,?,'','','',?)";
    private final static String CHANGE = "update user set password = ? ,province_name = ? ,university_name = ? , score = ? where account = ? ";//修改数据，这个语句还需要改改。
    @Override
    public User login(String account,String password){
        Connection connection = null;//提升作用域
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        User user = new User();
        try {
            connection = C3P0Util.getConnection();
            preparedStatement = connection.prepareStatement(LOGIN);
            preparedStatement.setString(1, account);
            preparedStatement.setString(2, password);
            resultSet = preparedStatement.executeQuery();
            while (resultSet.next()){
                user.setAccount(resultSet.getString("account"));
                user.setPassword(resultSet.getString("password"));
                user.setProvince_name(resultSet.getString("province_name"));
                user.setUniversity_name(resultSet.getString("university_name"));
                user.setScore(resultSet.getString("score"));
                user.setManager_or_not(resultSet.getInt("manager_or_not"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            C3P0Util.release(resultSet, preparedStatement, connection);
        }
        return user;
    }

    @Override
    public void register(User user){
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            connection = C3P0Util.getConnection();
            preparedStatement = connection.prepareStatement(REGISTER);
            preparedStatement.setString(1, user.getAccount());
            preparedStatement.setString(2, user.getPassword());
            preparedStatement.setInt(3, user.getManager_or_not());
            preparedStatement.execute();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            C3P0Util.release(null, preparedStatement, connection);
        }
    }

    @Override
    public boolean change(User user){
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        int result = 0;//标识改变了多少条数据
        try{
            connection = C3P0Util.getConnection();
            preparedStatement = connection.prepareStatement(CHANGE);
            preparedStatement.setString(1, user.getPassword());
            preparedStatement.setString(2, user.getProvince_name());
            preparedStatement.setString(3, user.getUniversity_name());
            preparedStatement.setString(4, user.getScore());
            preparedStatement.setString(5, user.getAccount());
            result = preparedStatement.executeUpdate();
        }catch (Exception e) {
            e.printStackTrace();
        } finally {
            C3P0Util.release(null, preparedStatement, connection);
        }
        return result > 0 ? true : false;
    }
    private final static String USER_List = "select * from user ";

    public List<User> show(){
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        List<User> list = new ArrayList<>();
        try {
            connection = C3P0Util.getConnection();
            preparedStatement = connection.prepareStatement(USER_List);
            resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                User user = new User();
                user.setAccount(resultSet.getString("account"));
                user.setUniversity_name(resultSet.getString("university_name"));
                user.setScore(resultSet.getString("score"));
                user.setProvince_name(resultSet.getString("province_name"));
                user.setManager_or_not(resultSet.getInt("manager_or_not"));
                System.out.println(user.getAccount());
                list.add(user);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            C3P0Util.release(resultSet, preparedStatement, connection);
        }
        return list;
    }
    private final static String DELETE = "delete from user where account = ?";

    public void delete(String account){
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            connection = C3P0Util.getConnection();
            preparedStatement = connection.prepareStatement(DELETE);
            preparedStatement.setString(1, account);
            preparedStatement.execute();
            System.out.println(account);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            C3P0Util.release(null, preparedStatement, connection);
        }
    }
}
