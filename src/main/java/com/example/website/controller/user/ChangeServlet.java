package com.example.website.controller.user;

import com.example.website.entity.User;
import com.example.website.service.UserService;
import com.example.website.service.impl.UserServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.regex.Pattern;

@WebServlet("/change")
public class ChangeServlet extends HttpServlet {
    @Override
    protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        User userAccount =(User) request.getSession().getAttribute("user");

        String account = userAccount.getAccount();
        int manager_or_not = userAccount.getManager_or_not();
        String password = request.getParameter("password");
        String province_name = request.getParameter("province_name");
        String university_name = request.getParameter("university_name");
        String score = request.getParameter("score");
        User user = new User();
        Pattern pattern = Pattern.compile("^[-\\+]?[\\d]*$");
        if(pattern.matcher(score).matches()){
            System.out.println(score);
            user.setScore(score);
        }else{
            user.setScore("0");
        }
        user.setAccount(account);
        user.setPassword(password);
        user.setProvince_name(province_name);
        user.setUniversity_name(university_name);

        user.setManager_or_not(manager_or_not);
        UserService userService = new UserServiceImpl();
        if (user.getAccount() != null && !user.getAccount().equals("") && user.getPassword() != null && !user.getPassword().equals("")) {
            userService.change(user);
            request.getSession().setAttribute("user", user);//把用户信息存储到session域
            request.getRequestDispatcher("/basic_information.jsp").forward(request, response);//使用请求转发
        }else{
            request.getRequestDispatcher("/basic_information.jsp").forward(request, response);//使用请求转发
        }

    }
}
