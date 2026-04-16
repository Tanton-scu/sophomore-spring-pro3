package com.example.website.dao.impl;

import com.example.website.dao.WholeDao;
import com.example.website.entity.Whole;
import com.example.website.utils.C3P0Util;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Formatter;
import java.util.List;


public class WholeDaoImpl implements WholeDao {

    //private final static String SEARCH = "select * from province join university,major,universityscoreline,majorscoreline where province.province_name like \"%?%\" and university.university_name like \"%?%\" and major.major_name like \"%?%\"";

    public List<Whole> search(String university_name, String province_name, String major_name) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        List<Whole> list = new ArrayList<>();
        try {
            connection = C3P0Util.getConnection();
            String SEARCH = "select * from universityscoreline as c join (select * from majorscoreline as a join (select * from province join university where province.province_name like '%" + province_name + "%' and university.university_name like '%" + university_name + "%') as b using(province_name,university_name) where a.major_name like '%" + major_name + "%') as d using(province_name,university_name)";
            System.out.println(SEARCH);
            preparedStatement = connection.prepareStatement(SEARCH);
            System.out.println(preparedStatement);
            resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                Whole whole = new Whole();
                whole.setUniversity_name(resultSet.getString("university_name"));
                whole.setEnrollment_num(resultSet.getString("enrollment_num"));
                whole.setUniversity_location(resultSet.getString("university_location"));
                whole.setPeople_ratio(resultSet.getString("people_ratio"));
                whole.setProvince_name(resultSet.getString("province_name"));
                whole.setMinimum_score_line(resultSet.getString("minimum_score_line"));
                whole.setLowest_rank(resultSet.getString("lowest_rank"));
                whole.setMajor_name(resultSet.getString("major_name"));
                whole.setScore_line(resultSet.getString("score_line"));
                whole.setScore_rank(resultSet.getString("score_rank"));
                System.out.println(whole.getProvince_name());
                list.add(whole);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            C3P0Util.release(resultSet, preparedStatement, connection);
        }
        return list;
    }

    public int admission_result(String university_name, String major_name, String province_name, String score) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        String score_line = "";
        String minimum_socre_line = "";

        System.out.println(province_name);
        try {
            connection = C3P0Util.getConnection();
            String SEARCH = "select score_line,minimum_score_line from universityscoreline as c join (select * from majorscoreline as a join (select * from province join university where province.province_name like '%" + province_name + "%' and university.university_name like '%" + university_name + "%') as b using(province_name,university_name) where a.major_name like '%" + major_name + "%') as d using(province_name,university_name)";
            preparedStatement = connection.prepareStatement(SEARCH);
            System.out.println(SEARCH);
            resultSet = preparedStatement.executeQuery();
            List<String> list = new ArrayList<>();
            while (resultSet.next()) {
                score_line = resultSet.getString("score_line");
                minimum_socre_line = resultSet.getString("minimum_score_line");
                System.out.println(minimum_socre_line);
                list.add(score_line);
            }
            if(list.isEmpty()){
                return -1;
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            C3P0Util.release(resultSet, preparedStatement, connection);
        }
        if (score.compareTo(score_line) > 0&&university_name!=null&&!university_name.equals("")&&major_name!=null&&!major_name.equals("") ){
            return 1;
        } else if (score.compareTo(minimum_socre_line) >= 0&&university_name!=null&&!university_name.equals("")) {
            return 0;
        } else {
            return -1;
        }
    }

    public List<Whole> recommend(String favorite_university, String favorite_province, String favorite_major, String province_name, String score) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        List<Whole> list = new ArrayList<>();
        try {
            connection = C3P0Util.getConnection();
            String SEARCH1 = "select * from universityscoreline as c join (select * from majorscoreline as a join (select * from province join university where province.province_name like '%" + province_name + "%' and university.university_name like '%" + favorite_university + "%'and university.university_location like'%" + favorite_province + "%') as b using(province_name,university_name) where a.major_name like '%" + favorite_major + "%') as d using(province_name,university_name)";
            System.out.println(SEARCH1);
            preparedStatement = connection.prepareStatement(SEARCH1);
            System.out.println(preparedStatement);
            resultSet = preparedStatement.executeQuery();
                while (resultSet.next()) {
                    Whole whole = new Whole();
                    whole.setUniversity_name(resultSet.getString("university_name"));
                    whole.setEnrollment_num(resultSet.getString("enrollment_num"));
                    whole.setUniversity_location(resultSet.getString("university_location"));
                    whole.setPeople_ratio(resultSet.getString("people_ratio"));
                    whole.setProvince_name(resultSet.getString("province_name"));
                    whole.setMinimum_score_line(resultSet.getString("minimum_score_line"));
                    whole.setLowest_rank(resultSet.getString("lowest_rank"));
                    whole.setMajor_name(resultSet.getString("major_name"));
                    whole.setScore_line(resultSet.getString("score_line"));
                    whole.setScore_rank(resultSet.getString("score_rank"));
                    String recommend_degree = "";
                    recommend_degree =
                            new Formatter().format("%.2f", ((1 - Math.abs((Double.parseDouble(score) - Double.parseDouble(whole.getScore_line())) - 5)) * 0.1)
                                    + Double.parseDouble(whole.getEnrollment_num()) * 0.01
                                    + ((Double.parseDouble(score) - Double.parseDouble(whole.getMinimum_score_line())) * 0.01)
                            ).toString();

                    whole.setRecommend_degree(recommend_degree);
                    System.out.println(recommend_degree);
                    list.add(whole);
                }
                if (list.isEmpty()) {
                    String SEARCH2 = "select * from universityscoreline as c join (select * from majorscoreline as a join (select * from province join university where province.province_name like '%" + province_name + "%' and university.university_name like '%%'and university.university_location like'%" + favorite_province + "%') as b using(province_name,university_name) where a.major_name like '%" + favorite_major + "%') as d using(province_name,university_name)";
                    System.out.println(SEARCH2);
                    preparedStatement = connection.prepareStatement(SEARCH2);
                    System.out.println(preparedStatement);
                    resultSet = preparedStatement.executeQuery();
                    while (resultSet.next()) {
                        Whole whole = new Whole();
                        whole.setUniversity_name(resultSet.getString("university_name"));
                        whole.setEnrollment_num(resultSet.getString("enrollment_num"));
                        whole.setUniversity_location(resultSet.getString("university_location"));
                        whole.setPeople_ratio(resultSet.getString("people_ratio"));
                        whole.setProvince_name(resultSet.getString("province_name"));
                        whole.setMinimum_score_line(resultSet.getString("minimum_score_line"));
                        whole.setLowest_rank(resultSet.getString("lowest_rank"));
                        whole.setMajor_name(resultSet.getString("major_name"));
                        whole.setScore_line(resultSet.getString("score_line"));
                        whole.setScore_rank(resultSet.getString("score_rank"));
                        String recommend_degree = "";
                        recommend_degree =
                                new Formatter().format("%.2f", ((1 - Math.abs((Double.parseDouble(score) - Double.parseDouble(whole.getScore_line())) - 5)) * 0.1)
                                        + Double.parseDouble(whole.getEnrollment_num()) * 0.01
                                        + ((Double.parseDouble(score) - Double.parseDouble(whole.getMinimum_score_line())) * 0.01)
                                ).toString();

                        whole.setRecommend_degree(recommend_degree);
                        System.out.println(recommend_degree);
                        list.add(whole);
                        System.out.println(whole.getScore_line());
                    }
                }
                if (list.isEmpty()) {
                    String SEARCH3 = "select * from universityscoreline as c join (select * from majorscoreline as a join (select * from province join university where province.province_name like '%" + province_name + "%' and university.university_name like '%%'and university.university_location like'%%') as b using(province_name,university_name) where a.major_name like '%" + favorite_major + "%') as d using(province_name,university_name)";
                    System.out.println(SEARCH3);
                    preparedStatement = connection.prepareStatement(SEARCH3);
                    System.out.println(preparedStatement);
                    resultSet = preparedStatement.executeQuery();
                    while (resultSet.next()) {
                        Whole whole = new Whole();
                        whole.setUniversity_name(resultSet.getString("university_name"));
                        whole.setEnrollment_num(resultSet.getString("enrollment_num"));
                        whole.setUniversity_location(resultSet.getString("university_location"));
                        whole.setPeople_ratio(resultSet.getString("people_ratio"));
                        whole.setProvince_name(resultSet.getString("province_name"));
                        whole.setMinimum_score_line(resultSet.getString("minimum_score_line"));
                        whole.setLowest_rank(resultSet.getString("lowest_rank"));
                        whole.setMajor_name(resultSet.getString("major_name"));
                        whole.setScore_line(resultSet.getString("score_line"));
                        whole.setScore_rank(resultSet.getString("score_rank"));
                        String recommend_degree = "";
                        recommend_degree =
                                new Formatter().format("%.2f", ((1 - Math.abs((Double.parseDouble(score) - Double.parseDouble(whole.getScore_line())) - 5)) * 0.1)
                                        + Double.parseDouble(whole.getEnrollment_num()) * 0.01
                                        + ((Double.parseDouble(score) - Double.parseDouble(whole.getMinimum_score_line())) * 0.01)
                                ).toString();

                        whole.setRecommend_degree(recommend_degree);
                        System.out.println(recommend_degree);
                        list.add(whole);
                    }
                }
                if (list.isEmpty()) {
                    String SEARCH4 = "select * from universityscoreline as c join (select * from majorscoreline as a join (select * from province join university where province.province_name like '%" + province_name + "%' and university.university_name like '%%'and university.university_location like'%" + favorite_province + "%') as b using(province_name,university_name) where a.major_name like '%%') as d using(province_name,university_name)";
                    System.out.println(SEARCH4);
                    preparedStatement = connection.prepareStatement(SEARCH4);
                    System.out.println(preparedStatement);
                    resultSet = preparedStatement.executeQuery();
                    while (resultSet.next()) {
                        Whole whole = new Whole();
                        whole.setUniversity_name(resultSet.getString("university_name"));
                        whole.setEnrollment_num(resultSet.getString("enrollment_num"));
                        whole.setUniversity_location(resultSet.getString("university_location"));
                        whole.setPeople_ratio(resultSet.getString("people_ratio"));
                        whole.setProvince_name(resultSet.getString("province_name"));
                        whole.setMinimum_score_line(resultSet.getString("minimum_score_line"));
                        whole.setLowest_rank(resultSet.getString("lowest_rank"));
                        whole.setMajor_name(resultSet.getString("major_name"));
                        whole.setScore_line(resultSet.getString("score_line"));
                        whole.setScore_rank(resultSet.getString("score_rank"));
                        String recommend_degree = "";
                        recommend_degree =
                                new Formatter().format("%.2f", ((1 - Math.abs((Double.parseDouble(score) - Double.parseDouble(whole.getScore_line())) - 5)) * 0.1)
                                        + Double.parseDouble(whole.getEnrollment_num()) * 0.01
                                        + ((Double.parseDouble(score) - Double.parseDouble(whole.getMinimum_score_line())) * 0.01)
                                ).toString();

                        whole.setRecommend_degree(recommend_degree);
                        System.out.println(recommend_degree);
                        list.add(whole);
                    }
                }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            C3P0Util.release(resultSet, preparedStatement, connection);
        }
        Collections.sort(list);
        return list;
    }

    public void add(String university_name, String university_location, String people_ratio, String province_name, String minimum_score_line, String lowest_rank, String major_name, String enrollment_num, String score_line, String score_rank)throws SQLIntegrityConstraintViolationException {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        try
        {
            connection = C3P0Util.getConnection();
            preparedStatement = connection.prepareStatement("select * from university where university_name = ?");
            preparedStatement.setString(1,university_name);
            resultSet = preparedStatement.executeQuery();
            List<String> list1 = new ArrayList<>();
            while (resultSet.next()) {
                list1.add(resultSet.getString("university_name"));
            }
            if(list1.isEmpty()) {
                String ADD_UNIVERSITY="insert into university values (?,?,?)";
                preparedStatement = connection.prepareStatement(ADD_UNIVERSITY);
                preparedStatement.setString(1, university_name);
                preparedStatement.setString(2, people_ratio);
                preparedStatement.setString(3, university_location);
                preparedStatement.executeUpdate();
            }
            preparedStatement = connection.prepareStatement("select * from province where province_name = ?");
            preparedStatement.setString(1,province_name);
            resultSet = preparedStatement.executeQuery();
            List<String> list2 = new ArrayList<>();
            while (resultSet.next()) {
                list2.add(resultSet.getString("province_name"));
            }
            if(list2.isEmpty()) {
                String ADD_PROVINCE = "insert into province values(?)";
                preparedStatement = connection.prepareStatement(ADD_PROVINCE);
                preparedStatement.setString(1, province_name);
                preparedStatement.executeUpdate();
            }
            preparedStatement = connection.prepareStatement("select * from major where major_name = ?");
            preparedStatement.setString(1,major_name);
            resultSet = preparedStatement.executeQuery();
            List<String> list3 = new ArrayList<>();
            while (resultSet.next()) {
                list3.add(resultSet.getString("major_name"));
            }
            if(list3.isEmpty()){
                String ADD_MAJOR = "insert into major values(?)";
                preparedStatement = connection.prepareStatement(ADD_MAJOR);
                preparedStatement.setString(1,major_name);
                preparedStatement.executeUpdate();
            }
            String ADD_UNIVERSITYSCORELINE="insert into universityscoreline values(null,?,?,?,?)";
            preparedStatement = connection.prepareStatement(ADD_UNIVERSITYSCORELINE);
            preparedStatement.setString(1,university_name);
            preparedStatement.setString(2, province_name);
            preparedStatement.setString(3, minimum_score_line);
            preparedStatement.setString(4, lowest_rank);
            preparedStatement.executeUpdate();
            String ADD_MAJORSCORELINE = "insert into majorscoreline values(null,?,?,?,?,?,?)";
            preparedStatement = connection.prepareStatement(ADD_MAJORSCORELINE);
            preparedStatement.setString(1,university_name);
            preparedStatement.setString(2, major_name);
            preparedStatement.setString(3, score_line);
            preparedStatement.setString(4, score_rank);
            preparedStatement.setString(5, province_name);
            preparedStatement.setString(6, enrollment_num);
            preparedStatement.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            C3P0Util.release(resultSet, preparedStatement, connection);
        }
    }
}
