<%--
  Created by IntelliJ IDEA.
  User: 大唐
  Date: 2023/7/16
  Time: 14:47
  To change this template use File | Settings | File Templates.
--%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>志愿填写</title>
    <link rel="stylesheet" href="layui-v2.8.4/layui/css/layui.css">
    <script src="layui-v2.8.4/layui/layui.js" type="text/javascript" charset="UTF-8"></script>
</head>
<body>
<button type="button" class="layui-btn">
    <a href="home.jsp"> <i class="layui-icon layui-icon-left"></i>
        返回</a>
</button>

模拟志愿填写：



<form  action="/admission_result" method="post">
    <div class="layui-form">
        第一志愿：
        <select lay-search="" lay-filter="demo-select-filter"name="university_name1">
            <option value="">请输入或选择第一志愿大学</option>
            <c:forEach items="${universityList}" var="university">
                <option value="${university.university_name}">${university.university_name}</option>
            </c:forEach>
        </select>
        <select lay-search="" lay-filter="demo-select-filter"name="major_name1">
            <option value="">请输入或选择第一志愿专业</option>
            <c:forEach items="${majorList}" var="major">
                <option value="${major.major_name}">${major.major_name}</option>
            </c:forEach>
        </select>
        <br>
        第二志愿：
        <select lay-search="" lay-filter="demo-select-filter"name="university_name2">
            <option value="">请输入或选择第二志愿大学</option>
            <c:forEach items="${universityList}" var="university">
                <option value="${university.university_name}">${university.university_name}</option>
            </c:forEach>
        </select>
        <select lay-search="" lay-filter="demo-select-filter"name="major_name2">
            <option value="">请输入或选择第二志愿专业</option>
            <c:forEach items="${majorList}" var="major">
                <option value="${major.major_name}">${major.major_name}</option>
            </c:forEach>
        </select>
        <br>
        第三志愿
        <select lay-search="" lay-filter="demo-select-filter"name="university_name3">
            <option value="">请输入或选择第三志愿大学</option>
            <c:forEach items="${universityList}" var="university">
                <option value="${university.university_name}">${university.university_name}</option>
            </c:forEach>
        </select>
        <select lay-search="" lay-filter="demo-select-filter"name="major_name3">
            <option value="">请输入或选择第三志愿专业</option>
            <c:forEach items="${majorList}" var="major">
                <option value="${major.major_name}">${major.major_name}</option>
            </c:forEach>
        </select>
    </div>
    <button type="submit" class="layui-btn" style="margin-top:10px;">
        <i class="layui-icon layui-icon-search">查看志愿录取结果</i>
    </button>
</form>
<div>${admission_result}</div>
</body>
</html>
