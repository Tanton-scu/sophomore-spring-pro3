package com.example.website.service.impl;

import com.example.website.dao.MajorDao;
import com.example.website.dao.impl.MajorDaoImpl;
import com.example.website.entity.Whole;
import com.example.website.service.MajorService;

import java.util.List;

public class MajorServiceImpl implements MajorService {
    private MajorDao majorDao = new MajorDaoImpl();

    public void addMajor(String major_name){
        majorDao.addMajor(major_name);
    }
    public List<Whole> showMajor(){
        return majorDao.showMajor();
    }
    public void deleteMajor(String major_name){
        majorDao.deleteMajor(major_name);
    }
}
