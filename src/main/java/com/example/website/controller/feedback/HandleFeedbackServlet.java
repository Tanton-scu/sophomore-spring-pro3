package com.example.website.controller.feedback;

import com.example.website.entity.Feedback;
import com.example.website.entity.User;
import com.example.website.service.FeedbackService;
import com.example.website.service.impl.FeedbackServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

import static java.lang.Integer.parseInt;

@WebServlet("/handleFeedback")
public class HandleFeedbackServlet extends HttpServlet {
    @Override
    protected void service (HttpServletRequest request, HttpServletResponse response)throws ServletException, IOException{
        User user =(User) request.getSession().getAttribute("user");
        String managerAccount = user.getAccount();
        String feedback_respond = request.getParameter("feedback_respond");
        int code = parseInt(request.getParameter("code"));
        FeedbackService feedbackService = new FeedbackServiceImpl();
        if (feedback_respond != null && !feedback_respond.equals("")) {
            //一个简单的判空！
            List<Feedback> list = feedbackService.handleFeedback(managerAccount, feedback_respond,code);
            request.getSession().setAttribute("feedbackList",list);
            request.getRequestDispatcher("/feedback.jsp").forward(request, response);//使用请求转发跳转到首页
        } else {
            System.out.println("失败？");
            request.getRequestDispatcher("/feedback.jsp").forward(request, response);
        }

    }
}
