package com.example.website.dao.impl;

import com.example.website.dao.FeedbackDao;
import com.example.website.entity.Feedback;
import com.example.website.utils.C3P0Util;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class FeedbackDaoImpl implements FeedbackDao {
    private final static String FEEDBACK_INSERT = "insert into feedback values(null,?,'',?,'')";
    private final static String FEEDBACK_List = "select * from feedback";
    @Override
    public List<Feedback> feedback(String userAccount, String feedback_content){
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        List<Feedback> list = new ArrayList<>();
        try {
            connection = C3P0Util.getConnection();
            preparedStatement = connection.prepareStatement(FEEDBACK_INSERT);
            preparedStatement.setString(1, userAccount);
            preparedStatement.setString(2, feedback_content);
            preparedStatement.execute();

            preparedStatement = connection.prepareStatement(FEEDBACK_List);
            resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                Feedback feedback = new Feedback();
                feedback.setCode(resultSet.getInt("code"));
                feedback.setUserAccount(resultSet.getString("userAccount"));
                feedback.setManagerAccount(resultSet.getString("managerAccount"));
                feedback.setFeedback_content(resultSet.getString("feedback_content"));
                feedback.setFeedback_respond(resultSet.getString("feedback_respond"));

                System.out.println(feedback.getCode());
                list.add(feedback);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            C3P0Util.release(null, preparedStatement, connection);
        }
        return list;
    }

    public List<Feedback> showFeedback(){
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        List<Feedback> list = new ArrayList<>();
        try {
            connection = C3P0Util.getConnection();
            preparedStatement = connection.prepareStatement(FEEDBACK_List);
            resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                Feedback feedback = new Feedback();
                feedback.setCode(resultSet.getInt("code"));
                feedback.setUserAccount(resultSet.getString("userAccount"));
                feedback.setManagerAccount(resultSet.getString("managerAccount"));
                feedback.setFeedback_content(resultSet.getString("feedback_content"));
                feedback.setFeedback_respond(resultSet.getString("feedback_respond"));
                System.out.println(feedback.getCode());
                list.add(feedback);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            C3P0Util.release(null, preparedStatement, connection);
        }
        return list;
    }
    private final static String FEEDBACK_HANDLE = "update feedback set managerAccount = ?,feedback_respond = ? where code = ?";

    public List<Feedback> handleFeedback(String managerAccount, String feedback_respond,int code){
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        List<Feedback> list = new ArrayList<>();
        try {
            connection = C3P0Util.getConnection();
            preparedStatement = connection.prepareStatement(FEEDBACK_HANDLE);
            preparedStatement.setString(1, managerAccount);
            preparedStatement.setString(2, feedback_respond);
            preparedStatement.setInt(3, code);

            preparedStatement.execute();

            preparedStatement = connection.prepareStatement(FEEDBACK_List);
            resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                Feedback feedback = new Feedback();
                feedback.setCode(resultSet.getInt("code"));
                feedback.setUserAccount(resultSet.getString("userAccount"));
                feedback.setManagerAccount(resultSet.getString("managerAccount"));
                feedback.setFeedback_content(resultSet.getString("feedback_content"));
                feedback.setFeedback_respond(resultSet.getString("feedback_respond"));
                System.out.println(feedback.getCode());
                list.add(feedback);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            C3P0Util.release(resultSet, preparedStatement, connection);
        }
        return list;
    }
}
