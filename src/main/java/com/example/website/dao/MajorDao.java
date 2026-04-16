package com.example.website.dao;

import com.example.website.entity.Whole;

import java.util.List;

public interface MajorDao {

    void addMajor(String major_name);
    List<Whole> showMajor();
    void deleteMajor(String major_name);

}
