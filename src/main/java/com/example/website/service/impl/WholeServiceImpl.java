package com.example.website.service.impl;

import com.example.website.dao.WholeDao;
import com.example.website.dao.impl.WholeDaoImpl;
import com.example.website.entity.Whole;
import com.example.website.service.WholeService;

import java.sql.SQLIntegrityConstraintViolationException;
import java.util.List;

public class WholeServiceImpl implements WholeService {
    private WholeDao wholeDao = new WholeDaoImpl();

    @Override
    public List<Whole> search(String university_name, String province_name, String major_name){
        return wholeDao.search(university_name,province_name,major_name);
    }
    public int admission_result(String university_name,String major_name,String province_name,String score){
        return wholeDao.admission_result(university_name,major_name,province_name,score);
    }
    public List<Whole> recommend(String favorite_university,String favorite_province,String favorite_major,String province_name,String score){
        return wholeDao.recommend(favorite_university,favorite_province,favorite_major,province_name, score);
    }
    public void add(String university_name,String university_location,String people_ratio,String province_name,String minimum_score_line,String lowest_rank,String major_name,String enrollment_num,String score_line,String score_rank)throws SQLIntegrityConstraintViolationException {
        wholeDao.add(university_name,university_location,people_ratio,province_name,minimum_score_line,lowest_rank,major_name,enrollment_num,score_line,score_rank);
    }


}
