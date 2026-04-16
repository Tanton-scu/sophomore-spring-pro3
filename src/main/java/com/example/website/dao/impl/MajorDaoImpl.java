package com.example.website.dao.impl;

import com.example.website.dao.MajorDao;
import com.example.website.entity.Whole;
import com.example.website.utils.C3P0Util;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class MajorDaoImpl implements MajorDao {

    public void addMajor(String major_name){
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            connection = C3P0Util.getConnection();
            String ADD = "insert into major values(?)";
            preparedStatement = connection.prepareStatement(ADD);
            preparedStatement.setString(1, major_name);
            preparedStatement.execute();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            C3P0Util.release(null, preparedStatement, connection);
        }
    }
    public  List<Whole> showMajor(){
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        List<Whole> list = new ArrayList<>();
        try {
            connection = C3P0Util.getConnection();
            String SHOW = "select * from major";
            preparedStatement = connection.prepareStatement(SHOW);
            resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                Whole whole = new Whole();
                whole.setMajor_name(resultSet.getString("major_name"));
                list.add(whole);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            C3P0Util.release(resultSet, preparedStatement, connection);
        }
        return list;
    }
    public  void deleteMajor(String major_name){
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            connection = C3P0Util.getConnection();
            String DELETE = "delete from major where major_name =?";
            preparedStatement = connection.prepareStatement(DELETE);
            preparedStatement.setString(1, major_name);
            preparedStatement.execute();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            C3P0Util.release(null, preparedStatement, connection);
        }
    }
}
