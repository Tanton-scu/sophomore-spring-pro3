package com.example.website.service;

import com.example.website.entity.Whole;

import java.util.List;

public interface MajorscorelineService {
    void addMajorscoreline(String university_name,String major_name,String score_line,String score_rank,String province_name,String enrollment_num);
    List<Whole> showMajorscoreline();
    void deleteMajorscoreline(int code);
}
