package com.example.website.service;

import com.example.website.entity.Whole;

import java.util.List;

public interface ProvinceService {
    void addProvince(String province_name);
    List<Whole> showProvince();
    void deleteProvince(String province_name);
}
