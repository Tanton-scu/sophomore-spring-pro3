package com.example.website.controller.universityscoreline;


import com.example.website.entity.Whole;
import com.example.website.service.UniversityscorelineService;
import com.example.website.service.impl.UniversityscorelineServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/addUniversityscoreline")

public class AddUniversityscorelineServlet extends HttpServlet {

    @Override
    protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        UniversityscorelineService universityscorelineService = new UniversityscorelineServiceImpl();
        String university_name = request.getParameter("university_name");
        String province_name = request.getParameter("province_name");
        String minimum_score_line = request.getParameter("minimum_score_line");
        String lowest_rank = request.getParameter("lowest_rank");
        if (university_name != null && !university_name.equals("")&&minimum_score_line != null && !minimum_score_line.equals("")&&
                lowest_rank != null && !lowest_rank.equals("")&& province_name != null && !province_name.equals("")) {
            universityscorelineService.addUniversityscoreline(university_name,province_name,minimum_score_line,lowest_rank);
            List<Whole> list = universityscorelineService.showUniversityscoreline();
            request.getSession().setAttribute("universityscorelineList", list);
            request.getRequestDispatcher("/universityscoreline.jsp").forward(request, response);//使用请求转发跳转
        }else {//否则注册不成功？
            System.out.println("不成功？");
            request.getRequestDispatcher("/universityscoreline.jsp").forward(request, response);//使用请求转发跳转
        }
    }
}