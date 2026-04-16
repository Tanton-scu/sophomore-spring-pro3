package com.example.website.service.impl;

import com.example.website.dao.MajorscorelineDao;
import com.example.website.dao.impl.MajorscorelineDaoImpl;
import com.example.website.entity.Whole;
import com.example.website.service.MajorscorelineService;

import java.util.List;

public class MajorscorelineServiceImpl implements MajorscorelineService {
    private MajorscorelineDao majorscorelineDao = new MajorscorelineDaoImpl();

    public void addMajorscoreline(String university_name,String major_name,String score_line,String score_rank,String province_name,String enrollment_num){
        majorscorelineDao.addMajorscoreline(university_name,major_name,score_line,score_rank,province_name,enrollment_num);
    }
    public List<Whole> showMajorscoreline(){
        return majorscorelineDao.showMajorscoreline();
    }
    public void deleteMajorscoreline(int code){
        majorscorelineDao.deleteMajorscoreline(code);
    }
}
