package com.example.website.service;

import com.example.website.entity.Whole;

import java.sql.SQLIntegrityConstraintViolationException;
import java.util.List;

public interface WholeService {
    List<Whole> search(String university_name, String province_name, String major_name);//查询信息
    int admission_result(String university_name,String major_name,String province_name,String score);//志愿是否录取
    List<Whole> recommend(String favorite_university,String favorite_province,String favorite_major,String province_name,String score);//查询信息
    void add(String university_name,String university_location,String people_ratio,String province_name,String minimum_score_line,String lowest_rank,String major_name,String enrollment_num,String score_line,String score_rank)throws SQLIntegrityConstraintViolationException;

}
