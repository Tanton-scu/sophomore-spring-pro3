package com.example.website.controller.whole;


import com.example.website.entity.User;
import com.example.website.entity.Whole;
import com.example.website.service.UserService;
import com.example.website.service.WholeService;
import com.example.website.service.impl.UserServiceImpl;
import com.example.website.service.impl.WholeServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/search")
public class SearchServlet  extends HttpServlet {
    @Override
    protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String university_name = request.getParameter("university_name");
        String province_name = request.getParameter("province_name");
        String major_name = request.getParameter("major_name");
        WholeService wholeService = new WholeServiceImpl();
        List<Whole> list = wholeService.search(university_name,province_name,major_name);
        if (!list.isEmpty()) {
            request.getSession().setAttribute("wholeList",list);
            request.getRequestDispatcher("/university_information.jsp").forward(request,response);
        }else{
            System.out.println("查询失败？");
            request.getRequestDispatcher("/university_information.jsp").forward(request,response);

        }
    }
}
