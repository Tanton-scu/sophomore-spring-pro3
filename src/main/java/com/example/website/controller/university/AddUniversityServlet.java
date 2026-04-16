package com.example.website.controller.university;

import com.example.website.entity.User;
import com.example.website.entity.Whole;
import com.example.website.service.UniversityService;
import com.example.website.service.UserService;
import com.example.website.service.impl.UniversityServiceImpl;
import com.example.website.service.impl.UserServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;


@WebServlet("/addUniversity")

public class AddUniversityServlet extends HttpServlet {
    @Override
    protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        UniversityService universityService = new UniversityServiceImpl();
        String university_name = request.getParameter("university_name");
        String people_ratio = request.getParameter("people_ratio");
        String university_location =request.getParameter("university_location");
        if (university_name != null && !university_name.equals("") &&  people_ratio!= null && ! people_ratio.equals("")
                &&  university_location!= null && ! university_location.equals("")) {
            universityService.addUniversity(university_name, people_ratio, university_location);
            List<Whole> list = universityService.showUniversity();
            request.getSession().setAttribute("universityList", list);
            request.getRequestDispatcher("/university.jsp").forward(request, response);//使用请求转发跳转
        }else {//否则注册不成功？
            System.out.println("不成功？");
            request.getRequestDispatcher("/university.jsp").forward(request, response);//使用请求转发跳转
        }
    }
}
