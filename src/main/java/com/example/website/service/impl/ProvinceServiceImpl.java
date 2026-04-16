package com.example.website.service.impl;

import com.example.website.dao.ProvinceDao;
import com.example.website.dao.impl.ProvinceDaoImpl;
import com.example.website.entity.Whole;
import com.example.website.service.ProvinceService;

import java.util.List;

public class ProvinceServiceImpl implements ProvinceService {
    private ProvinceDao provinceDao = new ProvinceDaoImpl();

    public void addProvince(String province_name){
        provinceDao.addProvince(province_name);
    }
    public List<Whole> showProvince(){
        return provinceDao.showProvince();
    }
    public void deleteProvince(String province_name){
        provinceDao.deleteProvince(province_name);
    }
}
