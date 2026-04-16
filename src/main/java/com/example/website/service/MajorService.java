package com.example.website.service;

import com.example.website.entity.Whole;

import java.util.List;

public interface MajorService {

    void addMajor(String major_name);
    List<Whole> showMajor();
    void deleteMajor(String major_name);

}
