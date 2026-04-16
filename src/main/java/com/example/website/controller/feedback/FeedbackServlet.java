package com.example.website.controller.feedback;

import com.example.website.entity.Feedback;
import com.example.website.entity.User;
import com.example.website.entity.Whole;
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


@WebServlet("/feedback")
public class FeedbackServlet extends HttpServlet{

    @Override
    protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        User user =(User) request.getSession().getAttribute("user");
        String userAccount = user.getAccount();
        String feedback_content = request.getParameter("feedback_content");
        FeedbackService feedbackService = new FeedbackServiceImpl();
        if (feedback_content != null && !feedback_content.equals("")) {
            //一个简单的判空！
            List<Feedback> list = feedbackService.feedback(userAccount, feedback_content);
            request.getSession().setAttribute("feedbackList",list);
            request.getRequestDispatcher("/feedback.jsp").forward(request, response);//使用请求转发跳转到首页
        } else {
            System.out.println("失败？");
            request.getRequestDispatcher("/feedback.jsp").forward(request, response);
        }
    }
}
