package com.example.website.controller.whole;

import com.example.website.entity.User;
import com.example.website.entity.Whole;
import com.example.website.service.WholeService;
import com.example.website.service.impl.WholeServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/recommend")
public class RecommendServlet extends HttpServlet {
    @Override
    protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        User user = (User) request.getSession().getAttribute("user");
        String province_name = user.getProvince_name();
        String score = user.getScore();
        String favorite_university = user.getUniversity_name();
        String favorite_major = request.getParameter("favorite_major");
        String favorite_province = request.getParameter("favorite_province");
        WholeService wholeService = new WholeServiceImpl();
        List<Whole> list = wholeService.recommend(favorite_university,favorite_province,favorite_major,province_name,score);
        if (!list.isEmpty()) {
            request.getSession().setAttribute("recommendList",list);
            System.out.println(list.isEmpty());
            request.getRequestDispatcher("/recommend_university.jsp").forward(request,response);
        }else{
            System.out.println("查询失败？");
            request.getRequestDispatcher("/recommend_university.jsp").forward(request,response);
        }
    }
}
