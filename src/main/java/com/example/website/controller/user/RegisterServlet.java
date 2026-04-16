package com.example.website.controller.user;

import com.example.website.entity.User;
import com.example.website.entity.Whole;
import com.example.website.service.MajorService;
import com.example.website.service.ProvinceService;
import com.example.website.service.UniversityService;
import com.example.website.service.UserService;
import com.example.website.service.impl.MajorServiceImpl;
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

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    @Override
    protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        //登录注册时，先获取所有的大学、省份、专业
        UniversityService universityService = new UniversityServiceImpl();
        List<Whole> list1 = universityService.showUniversity();
        request.getSession().setAttribute("universityList",list1);
        ProvinceService provinceService = new ProvinceServiceImpl();
        List<Whole> list2 = provinceService.showProvince();
        request.getSession().setAttribute("provinceList",list2);
        MajorService majorService = new MajorServiceImpl();
        List<Whole> list3 = majorService.showMajor();
        request.getSession().setAttribute("majorList",list3);

        String account = request.getParameter("account");
        String password = request.getParameter("password");
        System.out.println(request.getParameter("manager_or_not"));
        String check = request.getParameter("manager_or_not");
        System.out.println(check);
        int manager_or_not ;
        if(check==null){
            manager_or_not = 0;
        }else{
            manager_or_not = 1;
        }
        User user = new User();
        user.setAccount(account);
        user.setPassword(password);
        user.setManager_or_not(manager_or_not);
        UserService userService = new UserServiceImpl();
        if (user.getAccount() != null && !user.getAccount().equals("") && user.getPassword() != null && !user.getPassword().equals("")) {
            //一个简单的判空！
            userService.register(user);
            request.getSession().setAttribute("user", user);//把用户信息存储到session域
            request.getRequestDispatcher("/home.jsp").forward(request, response);//使用请求转发跳转到首页
        } else {//否则注册不成功？
            System.out.println("注册不成功？");
            request.getRequestDispatcher("/register.jsp").forward(request, response);
        }
    }
}
