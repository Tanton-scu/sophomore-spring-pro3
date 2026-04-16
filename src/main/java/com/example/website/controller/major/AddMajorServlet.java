package com.example.website.controller.major;

import com.example.website.entity.Whole;
import com.example.website.service.MajorService;
import com.example.website.service.impl.MajorServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/addMajor")

public class AddMajorServlet extends HttpServlet {
    @Override
    protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        MajorService majorService = new MajorServiceImpl();
        String major_name = request.getParameter("major_name");

        if (major_name != null && !major_name.equals("")) {
            majorService.addMajor(major_name);
            List<Whole> list = majorService.showMajor();
            request.getSession().setAttribute("majorList", list);
            request.getRequestDispatcher("/major.jsp").forward(request, response);//使用请求转发跳转
        }else {//否则注册不成功？
            System.out.println("不成功？");
            request.getRequestDispatcher("/major.jsp").forward(request, response);//使用请求转发跳转
        }
    }
}