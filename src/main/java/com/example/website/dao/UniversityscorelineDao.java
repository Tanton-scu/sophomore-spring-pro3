package com.example.website.dao;

import com.example.website.entity.Whole;

import java.util.List;

public interface UniversityscorelineDao {
    void addUniversityscoreline(String university_name,String province_name,String minimum_score_line,String lowest_rank);
    List<Whole> showUniversityscoreline();
    void deleteUniversityscoreline(int code);
}
