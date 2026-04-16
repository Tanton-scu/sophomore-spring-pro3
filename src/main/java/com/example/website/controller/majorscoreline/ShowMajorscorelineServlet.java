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

@WebServlet("/showMajorscoreline")
public class ShowMajorscorelineServlet extends HttpServlet { @Override
protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    MajorscorelineService majorscorelineService = new MajorscorelineServiceImpl();
    List<Whole> list = majorscorelineService.showMajorscoreline();
    request.getSession().setAttribute("majorscorelineList",list);
    request.getRequestDispatcher("/majorscoreline.jsp").forward(request, response);//使用请求转发跳转到首页
}

}