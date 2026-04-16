package com.example.website.entity;

public class User {

    private String account;
    private String password;
    private String province_name;//所在省份
    private String university_name;//目标院校
    private String score;//分数
    private int manager_or_not;//是否是管理员
    public User(){
    }

    public int getManager_or_not() {
        return manager_or_not;
    }

    public void setManager_or_not(int manager_or_not) {
        this.manager_or_not = manager_or_not;
    }

    public String getProvince_name() {
        return province_name;
    }

    public void setProvince_name(String province_name) {
        this.province_name = province_name;
    }

    public String getAccount() {
        return account;
    }

    public void setAccount(String account) {
        this.account = account;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getUniversity_name() {
        return university_name;
    }

    public void setUniversity_name(String university_name) {
        this.university_name = university_name;
    }

    public String getScore() {
        return score;
    }

    public void setScore(String score) {
        this.score = score;
    }

    @Override
    public String toString() {
        return "User{" +
                "account='" + account + '\'' +
                ", password='" + password + '\'' +
                ", university_name='" + university_name + '\'' +
                ", score='" + score + '\'' +
                '}';
    }

}
