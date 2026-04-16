package com.example.website.dao.impl;

import com.example.website.dao.UniversityscorelineDao;
import com.example.website.entity.Whole;
import com.example.website.utils.C3P0Util;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class UniversityscorelineDaoImpl implements UniversityscorelineDao {



    public  void addUniversityscoreline(String university_name,String province_name,String minimum_score_line,String lowest_rank){
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            connection = C3P0Util.getConnection();
            String ADD = "insert into universityscoreline values(null,?,?,?,?)";
            preparedStatement = connection.prepareStatement(ADD);
            preparedStatement.setString(1, university_name);
            preparedStatement.setString(2, province_name);
            preparedStatement.setString(3, minimum_score_line);
            preparedStatement.setString(4, lowest_rank);
            preparedStatement.execute();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            C3P0Util.release(null, preparedStatement, connection);
        }
    }
    public List<Whole> showUniversityscoreline(){
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        List<Whole> list = new ArrayList<>();
        try {
            connection = C3P0Util.getConnection();
            String SHOW = "select * from universityscoreline";
            preparedStatement = connection.prepareStatement(SHOW);
            resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                Whole whole = new Whole();
                whole.setCode(resultSet.getInt("code"));
                whole.setUniversity_name(resultSet.getString("university_name"));
                whole.setProvince_name(resultSet.getString("province_name"));
                whole.setMinimum_score_line(resultSet.getString("minimum_score_line"));
                whole.setLowest_rank(resultSet.getString("lowest_rank"));
                list.add(whole);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            C3P0Util.release(resultSet, preparedStatement, connection);
        }
        return list;
    }
    public void deleteUniversityscoreline(int code){
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            connection = C3P0Util.getConnection();
            String DELETE = "delete from universityscoreline where code =?";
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
