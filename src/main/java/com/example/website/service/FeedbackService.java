package com.example.website.service;

import com.example.website.entity.Feedback;

import java.util.List;

public interface FeedbackService {
    List<Feedback> feedback(String userAccount, String feedback_content);//用户反馈
    List<Feedback> showFeedback();//查看所有的反馈
    List<Feedback> handleFeedback(String managerAccount, String feedback_respond,int code);//管理员对反馈进行处理

}
