package com.example.website.controller.province;

import com.example.website.entity.Whole;
import com.example.website.service.ProvinceService;
import com.example.website.service.impl.ProvinceServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/showProvince")
public class ShowProvinceServlet extends HttpServlet { @Override
protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    ProvinceService provinceService = new ProvinceServiceImpl();
    List<Whole> list = provinceService.showProvince();
    request.getSession().setAttribute("provinceList",list);
    request.getRequestDispatcher("/province.jsp").forward(request, response);//使用请求转发跳转到首页
}

}