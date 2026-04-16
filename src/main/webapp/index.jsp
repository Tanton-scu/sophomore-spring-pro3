<%--
  Created by IntelliJ IDEA.
  User: 大唐
  Date: 2023/7/15
  Time: 9:32
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Welcome</title>
    <link rel="stylesheet" href="layui-v2.8.4/layui/css/layui.css">
    <script src="layui-v2.8.4/layui/layui.js" type="text/javascript" charset="UTF-8"></script>
    <style>
        .background-image {
            background-image: url(images/背景图.jpeg);
            background-repeat: no-repeat;
            background-size: cover;
            position: relative;
            width: 100%;
            height: 100vh;
        }

        .content {
            position: absolute;
            top: 50%;
            left: 50%;
            transform: translate(-50%, -50%);
            text-align: center;
        }

        .custom-button {
            display: inline-block;
            padding: 10px 20px;
            font-size: 16px;
            color: #ffffff;
            background-color: #008CBA;
            border: none;
            border-radius: 5px;
            text-decoration: none;
            width: 197px;
            height: 80px;
        }
    </style>
</head>
<body>
<div class="background-image">
    <div class="content">
        欢迎进入高考志愿模拟系统
        <br>
        <div>----------------------------------------------------------------</div>
        <button class="custom-button"><a href="login.jsp">去登录</a></button>
        <%--（点击后跳转到login.jsp）--%>
        <div>----------------------------------------------------------------</div>
        <button class="custom-button"><a href="register.jsp">去注册</a></button>
        <%--（点击后跳转到register.jsp）--%>
        <div>----------------------------------------------------------------</div>
    </div>
</div>
</body>
</html>
