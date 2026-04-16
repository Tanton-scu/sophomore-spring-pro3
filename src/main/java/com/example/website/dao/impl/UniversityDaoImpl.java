package com.example.website.dao.impl;

import com.example.website.dao.UniversityDao;
import com.example.website.entity.Feedback;
import com.example.website.entity.Whole;
import com.example.website.utils.C3P0Util;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Formatter;
import java.util.List;

public class UniversityDaoImpl implements UniversityDao {

    public void addUniversity(String university_name,String people_ratio,String university_location){
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            connection = C3P0Util.getConnection();
            String ADD = "insert into university values(?,?,?)";
            preparedStatement = connection.prepareStatement(ADD);
            preparedStatement.setString(1, university_name);
            preparedStatement.setString(2, people_ratio);
            preparedStatement.setString(3, university_location);
            preparedStatement.execute();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            C3P0Util.release(null, preparedStatement, connection);
        }
    }
    public List<Whole> showUniversity(){
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        List<Whole> list = new ArrayList<>();
        try {
            connection = C3P0Util.getConnection();
            String SHOW = "select * from university";
            preparedStatement = connection.prepareStatement(SHOW);
            resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                Whole whole = new Whole();
                whole.setUniversity_name(resultSet.getString("university_name"));
                whole.setUniversity_location(resultSet.getString("university_location"));
                whole.setPeople_ratio(resultSet.getString("people_ratio"));
                list.add(whole);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            C3P0Util.release(resultSet, preparedStatement, connection);
        }
        return list;
    }
    public void deleteUniversity(String university_name){
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            connection = C3P0Util.getConnection();
            String DELETE = "delete from university where university_name =?";
            preparedStatement = connection.prepareStatement(DELETE);
            preparedStatement.setString(1, university_name);
            preparedStatement.execute();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            C3P0Util.release(null, preparedStatement, connection);
        }
    }
}
