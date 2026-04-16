<%--
  Created by IntelliJ IDEA.
  User: 大唐
  Date: 2023/7/18
  Time: 10:34
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html>
<head>
    <title>大学信息查询</title>
    <link rel="stylesheet" href="layui-v2.8.4/layui/css/layui.css">
    <script src="layui-v2.8.4/layui/layui.js" type="text/javascript" charset="UTF-8"></script>
    <script>
        function submitForm(university){
            console.log(university);
            var result = confirm("确认要删除吗？");
            if(result){
                document.getElementById("universityParam").value = university;
                document.getElementById("deleteForm").submit();
            }
        }
    </script>
</head>

<body>
<button type="button" class="layui-btn"a href="university_information.jsp">
    <i class="layui-icon layui-icon-left"></i>
    <a href="university_information.jsp">返回</a>
</button>

<form action="/showUniversity" method="post">
    <button type="submit" class="layui-btn" style="margin-top:10px;">
        <i class="layui-icon layui-icon-search">查看大学列表</i>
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
            <th></th>
        </tr>
        <c:forEach items="${universityList}" var="university">
            <tr>
                <td>${university.university_name}</td>
                <td>${university.university_location}</td>
                <td>${university.people_ratio}</td>
                <form action="/deleteUniversity"id="deleteForm" method="post">
                    <input type="hidden"id="universityParam" name="university_name"value="">
                    <td>
                        <button type="button"onclick="submitForm('${university.university_name}')" class="layui-btn layui-btn-fluid">删除</button>
                    </td>
                </form>
            </tr>
        </c:forEach>
    </table>
</div>
<form class="layui-form" action="/addUniversity" method="post">
    <div class="layui-form-item">
        <label class="layui-form-label">大学名</label>
        <div class="layui-input-block">
            <input type="text" name="university_name" lay-verify="required" placeholder="请输入要添加的大学名(如四川大学),不可为空" autocomplete="off" class="layui-input">
        </div>
    </div>
    <div class="layui-form-item">
        <label class="layui-form-label">省市名</label>
        <div class="layui-input-block">
            <input type="text" name="university_location" lay-verify="required" placeholder="请输入要添加的大学所处省市(如四川省),不可为空" autocomplete="off" class="layui-input">
        </div>
    </div>
    <div class="layui-form-item">
        <label class="layui-form-label">男女比例</label>
        <div class="layui-input-block">
            <input type="text" name="people_ratio" lay-verify="required" placeholder="请输入要添加的大学男女比例(如45%:55%),不可为空" autocomplete="off" class="layui-input">
        </div>
    </div>
    <button type="submit" class="layui-btn" style="margin-top:10px;margin-left:50px;">
        <i class="layui-icon layui-icon-addition">添加大学</i>
    </button>
</form>
</body>
</html>
