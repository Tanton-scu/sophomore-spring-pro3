package com.example.website.service.impl;

import com.example.website.dao.UniversityscorelineDao;
import com.example.website.dao.impl.UniversityscorelineDaoImpl;
import com.example.website.entity.Whole;
import com.example.website.service.UniversityscorelineService;

import java.util.List;

public class UniversityscorelineServiceImpl implements UniversityscorelineService {
    private UniversityscorelineDao universityscorelineDao = new UniversityscorelineDaoImpl();

    public void addUniversityscoreline(String university_name,String province_name,String minimum_score_line,String lowest_rank){
        universityscorelineDao.addUniversityscoreline(university_name,province_name,minimum_score_line,lowest_rank);
    }
    public List<Whole> showUniversityscoreline(){
        return universityscorelineDao.showUniversityscoreline();
    }
    public void deleteUniversityscoreline(int code){
        universityscorelineDao.deleteUniversityscoreline(code);
    }
}
