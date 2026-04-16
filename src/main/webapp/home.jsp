<%--
  Created by IntelliJ IDEA.
  User: 大唐
  Date: 2023/7/15
  Time: 9:11
  To change this template use File | Settings | File Templates.
--%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Home</title>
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
        .custom-button1 {
            display: inline-block;
            padding: 10px 20px;
            font-size: 16px;
            color: #ffffff;
            background-color: #008CBA;
            border: none;
            border-radius: 5px;
            text-decoration: none;
            width: 80px; /* 原来的197px除以5 */
            height: 35px; /* 原来的80px除以5 */
        }
    </style>
    <script>
        layui.use(function(){
            var carousel = layui.carousel;
            // 渲染 - 图片轮播
            carousel.render({
                elem: '#ID-carousel-demo-image',
                width: '360px',
                height: '180px',
                interval: 3000
            });
        });
    </script>
</head>
<body>


<div class="background-image">
    <button type="button" class="layui-btn">
        <a href="index.jsp"> <i class="layui-icon layui-icon-left"></i>
            返回</a>
    </button>


    <div class="content">
        <div>----------------------------------------------------------------</div>
        <button class="custom-button"><a href="basic_information.jsp">个人信息</a></button>
        <div>----------------------------------------------------------------</div>
        <button class="custom-button"><a href="feedback.jsp">意见反馈</a></button>
        <div>----------------------------------------------------------------</div>
        <button class="custom-button"><a href="university_information.jsp">大学信息</a></button>
        <div>----------------------------------------------------------------</div>
        <c:if test="${user.manager_or_not!=1}">
            <button class="custom-button"><a href="volunteer_fill.jsp">模拟志愿填写</a></button>
            <div>----------------------------------------------------------------</div>
            <button class="custom-button"><a href="recommend_university.jsp">推荐院校专业</a></button>
        </c:if>
        <div class="layui-carousel" id="ID-carousel-demo-image">
            <div carousel-item>
                <div><img src="images/大学5.png"></div>
                <div><img src="images/大学1.png"></div>
                <div><img src="images/大学2.png"></div>
                <div><img src="images/大学3.png"></div>
                <div><img src="images/大学4.png"></div>
            </div>
        </div>
    </div>
</div>

</body>
</html>
