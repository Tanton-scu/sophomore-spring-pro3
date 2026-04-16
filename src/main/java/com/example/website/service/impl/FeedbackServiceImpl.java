package com.example.website.service.impl;

import com.example.website.dao.FeedbackDao;
import com.example.website.dao.impl.FeedbackDaoImpl;
import com.example.website.entity.Feedback;
import com.example.website.service.FeedbackService;

import java.util.List;

public class FeedbackServiceImpl implements FeedbackService {
    private FeedbackDao feedbackDao = new FeedbackDaoImpl();
    @Override
    public List<Feedback> feedback(String userAccount, String feedback_content){
        return feedbackDao.feedback(userAccount,feedback_content);
    }
    public List<Feedback> showFeedback(){
        return feedbackDao.showFeedback();
    }
    public List<Feedback> handleFeedback(String managerAccount, String feedback_respond,int code){
        return feedbackDao.handleFeedback( managerAccount, feedback_respond ,code);
    }

}
