<%--
  Created by IntelliJ IDEA.
  User: 大唐
  Date: 2023/7/18
  Time: 10:35
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html>
<head>
    <title>大学在省份的录取</title>
    <link rel="stylesheet" href="layui-v2.8.4/layui/css/layui.css">
    <script src="layui-v2.8.4/layui/layui.js" type="text/javascript" charset="UTF-8"></script>
    <script>
        function submitForm(code){
            console.log(code);
            var result = confirm("确认要删除吗？");
            if(result){
                document.getElementById("codeParam").value = code;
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
<form action="/showUniversityscoreline" method="post">
    <button type="submit" class="layui-btn" style="margin-top:10px;">
        <i class="layui-icon layui-icon-search">查看大学录取列表</i>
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
            <th>编号</th>
            <th>大学名</th>
            <th>在该省份招生</th>
            <th>最低分数线</th>
            <th>最低位次</th>
            <th></th>
        </tr>
        <c:forEach items="${universityscorelineList}" var="universityscoreline">
            <tr>
                <td>${universityscoreline.code}</td>
                <td>${universityscoreline.university_name}</td>
                <td>${universityscoreline.province_name}</td>
                <td>${universityscoreline.minimum_score_line}</td>
                <td>${universityscoreline.lowest_rank}</td>
                <form action="/deleteUniversityscoreline"id="deleteForm" method="post">
                    <input type="hidden"id="codeParam" name="code"value="">
                    <td>
                        <button type="button"onclick="submitForm(${universityscoreline.code})" class="layui-btn layui-btn-fluid">删除</button>
                    </td>
                </form>
            </tr>
        </c:forEach>
    </table>
</div>

<form class="layui-form" action="/addUniversityscoreline" method="post">
    <div class="layui-form">
        <select lay-search="" lay-filter="demo-select-filter"name="university_name">
            <option value="">请输入或选择大学</option>
            <c:forEach items="${universityList}" var="university">
                <option value="${university.university_name}">${university.university_name}</option>
            </c:forEach>
        </select>
        <br>
        <select lay-search="" lay-filter="demo-select-filter"name="province_name">
            <option value="">请输入或选择省市</option>
            <c:forEach items="${provinceList}" var="province">
                <option value="${province.province_name}">${province.province_name}</option>
            </c:forEach>
        </select>
    </div>
    <br>
    <div class="layui-form-item">
        <label class="layui-form-label">分数线</label>
        <div class="layui-input-block">
            <input type="text" name="minimum_score_line" lay-verify="required" placeholder="请输入要添加的大学该省的最低招生分数线(如642),不可为空" autocomplete="off" class="layui-input">
        </div>
    </div>
    <div class="layui-form-item">
        <label class="layui-form-label">位次</label>
        <div class="layui-input-block">
            <input type="text" name="lowest_rank" lay-verify="required" placeholder="请输入要添加的大学在该省的最低招生位次（如5000）,不可为空" autocomplete="off" class="layui-input">
        </div>
    </div>
    <button type="submit" class="layui-btn" style="margin-top:10px;margin-left:50px;">
        <i class="layui-icon layui-icon-addition">添加大学省份录取信息</i>
    </button>
</form>
</body>
</html>
