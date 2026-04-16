package com.example.website.entity;

public class Whole implements Comparable<Whole>{
    //表university
    private String university_name;//大学名
    private String people_ratio;//大学男女比例
    private String university_location;//大学位置
    //表province
    private String province_name;//省份名
    //表universityscoreline
    private String minimum_score_line;//大学在该省份的最低分数线
    private String lowest_rank;//大学在该省份的最低位次
    //表major
    private String major_name;//专业名
    private String enrollment_num;//专业招生计划

    //表majorscoreline
    private String score_line;//大学在这个省份的这个专业的分数线
    private String score_rank;//大学在这个省份的这个专业的收分排名

    private String recommend_degree;//推荐度

    private int code;//编号

    public Whole(){}

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getRecommend_degree() {
        return recommend_degree;
    }

    public void setRecommend_degree(String recommend_degree) {
        this.recommend_degree = recommend_degree;
    }

    @Override
    public int compareTo(Whole whole) {//这个方法用来按照推荐度排序
        return whole.getRecommend_degree().compareTo(this.getRecommend_degree());
    }

    public String getUniversity_location() {
        return university_location;
    }

    public void setUniversity_location(String university_location) {
        this.university_location = university_location;
    }

    public String getUniversity_name() {
        return university_name;
    }

    public void setUniversity_name(String university_name) {
        this.university_name = university_name;
    }

    public String getEnrollment_num() {
        return enrollment_num;
    }

    public void setEnrollment_num(String enrollment_num) {
        this.enrollment_num = enrollment_num;
    }

    public String getPeople_ratio() {
        return people_ratio;
    }

    public void setPeople_ratio(String people_ratio) {
        this.people_ratio = people_ratio;
    }

    public String getProvince_name() {
        return province_name;
    }

    public void setProvince_name(String province_name) {
        this.province_name = province_name;
    }

    public String getMinimum_score_line() {
        return minimum_score_line;
    }

    public void setMinimum_score_line(String minimum_score_line) {
        this.minimum_score_line = minimum_score_line;
    }

    public String getLowest_rank() {
        return lowest_rank;
    }

    public void setLowest_rank(String lowest_rank) {
        this.lowest_rank = lowest_rank;
    }

    public String getMajor_name() {
        return major_name;
    }

    public void setMajor_name(String major_name) {
        this.major_name = major_name;
    }

    public String getScore_line() {
        return score_line;
    }

    public void setScore_line(String score_line) {
        this.score_line = score_line;
    }

    public String getScore_rank() {
        return score_rank;
    }

    public void setScore_rank(String score_rank) {
        this.score_rank = score_rank;
    }



}
