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

@WebServlet("/showUniversityscoreline")
public class ShowUniversityscorelineServlet extends HttpServlet { @Override
protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    UniversityscorelineService universityscorelineService = new UniversityscorelineServiceImpl();
    List<Whole> list = universityscorelineService.showUniversityscoreline();
    request.getSession().setAttribute("universityscorelineList",list);
    request.getRequestDispatcher("/universityscoreline.jsp").forward(request, response);//使用请求转发跳转到首页
}

}
