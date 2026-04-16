package com.example.website.controller.user;


import com.example.website.entity.Feedback;
import com.example.website.entity.User;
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

@WebServlet("/show")
public class ShowServlet extends HttpServlet {
    protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        UserService userService = new UserServiceImpl();
        List<User> list = userService.show();
        request.getSession().setAttribute("userList", list);
        request.getRequestDispatcher("/basic_information.jsp").forward(request, response);//使用请求转发跳转到首页
    }
}
