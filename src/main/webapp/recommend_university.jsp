<%--
  Created by IntelliJ IDEA.
  User: 大唐
  Date: 2023/7/16
  Time: 14:49
  To change this template use File | Settings | File Templates.
--%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>推荐院校专业</title>
    <link rel="stylesheet" href="layui-v2.8.4/layui/css/layui.css">
    <script src="layui-v2.8.4/layui/layui.js" type="text/javascript" charset="UTF-8"></script>
</head>
<body>
<button type="button" class="layui-btn">
    <a href="home.jsp"> <i class="layui-icon layui-icon-left"></i>
        返回</a>
</button>
查看推荐院校专业：

<form  action="/recommend" method="post">
    <div class="layui-form">
        <select lay-search="" lay-filter="demo-select-filter"name="favorite_major">
            <option value="">请输入或选择想学的专业</option>
            <c:forEach items="${majorList}" var="major">
                <option value="${major.major_name}">${major.major_name}</option>
            </c:forEach>
        </select>
        <select lay-search="" lay-filter="demo-select-filter"name="favorite_province">
            <option value="">请输入或选择想去的省份</option>
            <c:forEach items="${provinceList}" var="province">
                <option value="${province.province_name}">${province.province_name}</option>
            </c:forEach>
        </select>
        </div>
    <button type="submit" class="layui-btn" style="margin-top:10px;">
        <i class="layui-icon layui-icon-search">查看</i>
    </button>
</form>
<div>
    <table class="layui-table" lay-even>
    <colgroup>
        <col width="150">
        <col width="150">
        <col>
    </colgroup>
        <tr>
            <th>大学名</th>
            <th>大学所处省市</th>
            <th>大学男女比例</th>
            <th>大学在${user.province_name}的最低分数线</th>
            <th>大学在${user.province_name}的最低位次</th>
            <th>专业名</th>
            <th>专业招生人数</th>
            <th>该专业${user.province_name}分数线</th>
            <th>该专业${user.province_name}收分排名</th>
            <th>推荐度</th>
        </tr>
        <c:forEach items="${recommendList}" var="whole">
            <tr>
                <td>${whole.university_name}</td>
                <td>${whole.university_location}</td>
                <td>${whole.people_ratio}</td>
                <td>${whole.minimum_score_line}</td>
                <td>${whole.lowest_rank}</td>
                <td>${whole.major_name}</td>
                <td>${whole.enrollment_num}</td>
                <td>${whole.score_line}</td>
                <td>${whole.score_rank}</td>
                <td>${whole.recommend_degree}</td>
            </tr>
        </c:forEach>
    </table>
</div>
</body>
</html>
