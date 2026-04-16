package com.example.website.controller.whole;

import com.example.website.entity.User;
import com.example.website.service.WholeService;
import com.example.website.service.impl.WholeServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;



@WebServlet("/admission_result")
public class Admission_resultServlet extends HttpServlet {
    @Override
    protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String university_name1 = request.getParameter("university_name1");
        String major_name1 = request.getParameter("major_name1");
        String university_name2 = request.getParameter("university_name2");
        String major_name2 = request.getParameter("major_name2");
        String university_name3 = request.getParameter("university_name3");
        String major_name3 = request.getParameter("major_name3");
        User user = (User) request.getSession().getAttribute("user");
        String province_name = user.getProvince_name();
        String score = user.getScore();
        WholeService wholeService = new WholeServiceImpl();
        int first = wholeService.admission_result(university_name1,major_name1,province_name,score);
        if (first == 1 ){
            request.getSession().setAttribute("admission_result","志愿结果:很大可能被第一志愿专业录取！");
            request.getRequestDispatcher("/volunteer_fill.jsp").forward(request,response);
        }else if(first == 0){
            request.getSession().setAttribute("admission_result","志愿结果:很可能被第一志愿学校录取！");
            request.getRequestDispatcher("/volunteer_fill.jsp").forward(request,response);
        }else if(first == -1){
            int second = wholeService.admission_result(university_name2,major_name2,province_name,score);
            if (second == 1){
                request.getSession().setAttribute("admission_result","志愿结果:很大可能被第二志愿专业录取！");
                request.getRequestDispatcher("/volunteer_fill.jsp").forward(request,response);
            }else if(second == 0){
                request.getSession().setAttribute("admission_result","志愿结果:很可能被第二志愿学校录取！");
                request.getRequestDispatcher("/volunteer_fill.jsp").forward(request,response);
            }else if(second == -1){
                int third = wholeService.admission_result(university_name3,major_name3,province_name,score);
                if (third == 1){
                    request.getSession().setAttribute("admission_result","志愿结果:很大可能被第三志愿专业录取！");
                    request.getRequestDispatcher("/volunteer_fill.jsp").forward(request,response);
                }else if(third == 0){
                    request.getSession().setAttribute("admission_result","志愿结果:很可能被第三志愿学校录取！");
                    request.getRequestDispatcher("/volunteer_fill.jsp").forward(request,response);
                }else if(third == -1){
                    request.getSession().setAttribute("admission_result","志愿结果:很可能没有学校可以读！");
                    request.getRequestDispatcher("/volunteer_fill.jsp").forward(request,response);
                }
            }
        }
    }
}
