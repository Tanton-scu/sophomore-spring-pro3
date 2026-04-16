package com.example.website.dao;

import com.example.website.entity.Whole;

import java.util.List;

public interface ProvinceDao {

    void addProvince(String province_name);
    List<Whole> showProvince();
    void deleteProvince(String province_name);
}
