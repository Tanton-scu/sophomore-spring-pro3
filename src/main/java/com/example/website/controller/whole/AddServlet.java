package com.example.website.controller.whole;


import com.example.website.service.WholeService;
import com.example.website.service.impl.WholeServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLIntegrityConstraintViolationException;

@WebServlet("/add")
public class AddServlet  extends HttpServlet {
    @Override
    protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException  {
        String university_name = request.getParameter("university_name");
        String university_location = request.getParameter("university_location");
        String people_ratio = request.getParameter("people_ratio");
        String province_name = request.getParameter("province_name");
        String minimum_score_line = request.getParameter("minimum_score_line");
        String lowest_rank = request.getParameter("lowest_rank");
        String major_name = request.getParameter("major_name");
        String enrollment_num = request.getParameter("enrollment_num");
        String score_line = request.getParameter("score_line");
        String score_rank = request.getParameter("score_rank");
        WholeService wholeService = new WholeServiceImpl();
        if (university_name != null && !university_name.equals("") && university_location != null && !university_location.equals("") &&
                people_ratio != null && !people_ratio.equals("") && province_name != null && !province_name.equals("") &&
                minimum_score_line != null && !minimum_score_line.equals("") && lowest_rank != null && !lowest_rank.equals("") &&
                major_name != null && !major_name.equals("") && enrollment_num != null && !enrollment_num.equals("") &&
                score_line != null && !score_line.equals("") && score_rank != null && !score_rank.equals("")) {
            try{
                wholeService.add(university_name, university_location, people_ratio, province_name, minimum_score_line, lowest_rank, major_name, enrollment_num, score_line, score_rank);
            }catch(SQLIntegrityConstraintViolationException e){
                e.printStackTrace();
            }
            request.getRequestDispatcher("/university_information.jsp").forward(request, response);
        } else {
            System.out.println("出错");
            request.getRequestDispatcher("/university_information.jsp").forward(request, response);
        }
    }
}