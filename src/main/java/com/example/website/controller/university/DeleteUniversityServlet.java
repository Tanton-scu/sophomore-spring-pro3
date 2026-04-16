package com.example.website.controller.university;


import com.example.website.entity.User;
import com.example.website.entity.Whole;
import com.example.website.service.UniversityService;
import com.example.website.service.impl.UniversityServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/deleteUniversity")
public class DeleteUniversityServlet extends HttpServlet {
    @Override
    protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        UniversityService universityService = new UniversityServiceImpl();
        String university_name = request.getParameter("university_name");
        universityService.deleteUniversity(university_name);
        System.out.println(university_name);
       // request
        List<Whole> list = universityService.showUniversity();
        request.getSession().setAttribute("universityList", list);
        request.getRequestDispatcher("/university.jsp").forward(request, response);//使用请求转发跳转到首页

    }
}
