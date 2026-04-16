package com.example.website.dao.impl;

import com.example.website.dao.MajorscorelineDao;
import com.example.website.entity.Whole;
import com.example.website.utils.C3P0Util;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class MajorscorelineDaoImpl implements MajorscorelineDao {

    public  void addMajorscoreline(String university_name,String major_name,String score_line,String score_rank,String province_name,String enrollment_num){
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            connection = C3P0Util.getConnection();
            String ADD = "insert into majorscoreline values(null,?,?,?,?,?,?)";
            preparedStatement = connection.prepareStatement(ADD);
            preparedStatement.setString(1, university_name);
            preparedStatement.setString(2, major_name);
            preparedStatement.setString(3, score_line);
            preparedStatement.setString(4, score_rank);
            preparedStatement.setString(5, province_name);
            preparedStatement.setString(6, enrollment_num);
            preparedStatement.execute();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            C3P0Util.release(null, preparedStatement, connection);
        }
    }
    public List<Whole> showMajorscoreline(){
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        List<Whole> list = new ArrayList<>();
        try {
            connection = C3P0Util.getConnection();
            String SHOW = "select * from majorscoreline";
            preparedStatement = connection.prepareStatement(SHOW);
            resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                Whole whole = new Whole();
                whole.setCode(resultSet.getInt("code"));
                whole.setUniversity_name(resultSet.getString("university_name"));
                whole.setMajor_name(resultSet.getString("major_name"));
                whole.setScore_line(resultSet.getString("score_line"));
                whole.setScore_rank(resultSet.getString("score_rank"));
                whole.setProvince_name(resultSet.getString("province_name"));
                whole.setEnrollment_num(resultSet.getString("enrollment_num"));
                list.add(whole);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            C3P0Util.release(resultSet, preparedStatement, connection);
        }
        return list;
    }
    public void deleteMajorscoreline(int code){
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            connection = C3P0Util.getConnection();
            String DELETE = "delete from majorscoreline where code =?";
            preparedStatement = connection.prepareStatement(DELETE);
            preparedStatement.setInt(1, code);
            preparedStatement.execute();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            C3P0Util.release(null, preparedStatement, connection);
        }
    }

}
