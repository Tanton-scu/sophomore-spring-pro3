package com.example.website.service;

import com.example.website.entity.Whole;

import java.util.List;

public interface UniversityService {
    void addUniversity(String university_name,String people_ratio,String university_location);//添加大学
    List<Whole> showUniversity();//查看所有大学
    void deleteUniversity(String university_name);//删除大学
}
