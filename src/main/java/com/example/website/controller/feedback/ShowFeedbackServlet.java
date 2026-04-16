package com.example.website.controller.feedback;


import com.example.website.entity.Feedback;
import com.example.website.service.FeedbackService;
import com.example.website.service.UserService;
import com.example.website.service.impl.FeedbackServiceImpl;
import com.example.website.service.impl.UserServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/showFeedback")

public class ShowFeedbackServlet extends HttpServlet {
    @Override
    protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        FeedbackService feedbackService = new FeedbackServiceImpl();
        List<Feedback> list = feedbackService.showFeedback();
        request.getSession().setAttribute("feedbackList",list);
        request.getRequestDispatcher("/feedback.jsp").forward(request, response);//使用请求转发跳转到首页
    }
}