package com.example.website.controller.province;

import com.example.website.entity.User;
import com.example.website.entity.Whole;
import com.example.website.service.ProvinceService;
import com.example.website.service.UniversityService;
import com.example.website.service.UserService;
import com.example.website.service.impl.ProvinceServiceImpl;
import com.example.website.service.impl.UniversityServiceImpl;
import com.example.website.service.impl.UserServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;


@WebServlet("/addProvince")

public class AddProvinceServlet extends HttpServlet {
    @Override
    protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        ProvinceService provinceService = new ProvinceServiceImpl();
        String province_name = request.getParameter("province_name");

        if (province_name != null && !province_name.equals("")) {
            provinceService.addProvince(province_name);
            List<Whole> list = provinceService.showProvince();
            request.getSession().setAttribute("provinceList", list);
            request.getRequestDispatcher("/province.jsp").forward(request, response);//使用请求转发跳转
        }else {//否则注册不成功？
            System.out.println("不成功？");
            request.getRequestDispatcher("/province.jsp").forward(request, response);//使用请求转发跳转
        }
    }
}
