package com.example.website.service.impl;

import com.example.website.dao.FeedbackDao;
import com.example.website.dao.UniversityDao;
import com.example.website.dao.impl.FeedbackDaoImpl;
import com.example.website.dao.impl.UniversityDaoImpl;
import com.example.website.entity.Whole;
import com.example.website.service.UniversityService;

import java.util.List;

public class UniversityServiceImpl implements UniversityService {
    private UniversityDao universityDao = new UniversityDaoImpl();

    public void addUniversity(String university_name,String people_ratio,String university_location){
        universityDao.addUniversity(university_name,people_ratio,university_location);
    }
    public List<Whole> showUniversity(){
        return universityDao.showUniversity();
    }
    public void deleteUniversity(String university_name){
        universityDao.deleteUniversity(university_name);
    }
}
