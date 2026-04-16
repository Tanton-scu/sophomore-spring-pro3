package com.example.website.controller.majorscoreline;


import com.example.website.entity.Whole;
import com.example.website.service.MajorscorelineService;
import com.example.website.service.impl.MajorscorelineServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/deleteMajorscoreline")
public class DeleteMajorscorelineServlet extends HttpServlet {
    @Override
    protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        MajorscorelineService majorscorelineService = new MajorscorelineServiceImpl();
        System.out.println(request.getParameter("code"));
        int code = Integer.parseInt(request.getParameter("code"));
        System.out.println(code);
        majorscorelineService.deleteMajorscoreline(code);
        // request
        List<Whole> list = majorscorelineService.showMajorscoreline();
        request.getSession().setAttribute("majorscorelineList", list);
        request.getRequestDispatcher("/majorscoreline.jsp").forward(request, response);//使用请求转发跳转到首页

    }
}