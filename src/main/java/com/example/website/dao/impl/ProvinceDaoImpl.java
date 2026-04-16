package com.example.website.dao.impl;

import com.example.website.dao.ProvinceDao;
import com.example.website.entity.Whole;
import com.example.website.utils.C3P0Util;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ProvinceDaoImpl implements ProvinceDao {


    public void addProvince(String province_name){
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            connection = C3P0Util.getConnection();
            String ADD = "insert into province values(?)";
            preparedStatement = connection.prepareStatement(ADD);
            preparedStatement.setString(1, province_name);
            preparedStatement.execute();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            C3P0Util.release(null, preparedStatement, connection);
        }
    }
    public List<Whole> showProvince(){
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        List<Whole> list = new ArrayList<>();
        try {
            connection = C3P0Util.getConnection();
            String SHOW = "select * from province";
            preparedStatement = connection.prepareStatement(SHOW);
            resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                Whole whole = new Whole();
                whole.setProvince_name(resultSet.getString("province_name"));
                list.add(whole);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            C3P0Util.release(resultSet, preparedStatement, connection);
        }
        return list;
    }
    public void deleteProvince(String province_name){
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            connection = C3P0Util.getConnection();
            String DELETE = "delete from province where province_name =?";
            preparedStatement = connection.prepareStatement(DELETE);
            preparedStatement.setString(1, province_name);
            preparedStatement.execute();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            C3P0Util.release(null, preparedStatement, connection);
        }
    }
}
