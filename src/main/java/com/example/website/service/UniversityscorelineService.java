package com.example.website.service;

import com.example.website.entity.Whole;

import java.util.List;

public interface UniversityscorelineService {
    void addUniversityscoreline(String university_name,String province_name,String minimum_score_line,String lowest_rank);
    List<Whole> showUniversityscoreline();
    void deleteUniversityscoreline(int code);

}
