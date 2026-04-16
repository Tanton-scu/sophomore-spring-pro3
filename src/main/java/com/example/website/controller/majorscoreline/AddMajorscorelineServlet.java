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

@WebServlet("/addMajorscoreline")

public class AddMajorscorelineServlet extends HttpServlet {

    @Override
    protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        MajorscorelineService majorscorelineService = new MajorscorelineServiceImpl();
        String university_name = request.getParameter("university_name");
        String major_name = request.getParameter("major_name");
        String score_line = request.getParameter("score_line");
        String score_rank = request.getParameter("score_rank");
        String province_name = request.getParameter("province_name");
        String enrollment_num = request.getParameter("enrollment_num");
        if (university_name != null && !university_name.equals("")&&major_name != null && !major_name.equals("")&&
                score_line != null && !score_line.equals("")&&score_rank != null && !score_rank.equals("")&&
                province_name != null && !province_name.equals("")&&enrollment_num != null && !enrollment_num.equals("")) {
            majorscorelineService.addMajorscoreline(university_name,major_name,score_line,score_rank,province_name,enrollment_num);
            List<Whole> list = majorscorelineService.showMajorscoreline();
            request.getSession().setAttribute("majorscorelineList", list);
            request.getRequestDispatcher("/majorscoreline.jsp").forward(request, response);//使用请求转发跳转
        }else {//否则注册不成功？
            System.out.println("不成功？");
            request.getRequestDispatcher("/majorscoreline.jsp").forward(request, response);//使用请求转发跳转
        }
    }
}
