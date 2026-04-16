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
    <title>专业信息</title>
</head>
<link rel="stylesheet" href="layui-v2.8.4/layui/css/layui.css">
<script src="layui-v2.8.4/layui/layui.js" type="text/javascript" charset="UTF-8"></script>

<script>
    function submitForm(major){
        console.log(major);
        var result = confirm("确认要删除吗？");
        if(result){
            document.getElementById("majorParam").value = major;
            document.getElementById("deleteForm").submit();
        }
    }
</script>
<body>
<button type="button" class="layui-btn"a href="university_information.jsp">
    <i class="layui-icon layui-icon-left"></i>
    <a href="university_information.jsp">返回</a>
</button>
<form action="/showMajor" method="post">
    <button type="submit" class="layui-btn" style="margin-top:10px;">
        <i class="layui-icon layui-icon-search">查看专业列表</i>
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
            <th>专业名</th>
            <th></th>
        </tr>
        <c:forEach items="${majorList}" var="major">
            <tr>
                <td>${major.major_name}</td>
                <form action="/deleteMajor" id="deleteForm"method="post">
                    <input type="hidden"id="majorParam" name="major_name"value="">
                    <td>
                        <button type="button"onclick="submitForm('${major.major_name}')" class="layui-btn layui-btn-fluid">删除</button>
                    </td>
                </form>
            </tr>
        </c:forEach>
    </table>
</div>
<form class="layui-form" action="/addMajor" method="post">
    <div class="layui-form-item">
        <label class="layui-form-label">专业名</label>
        <div class="layui-input-block">
            <input type="text" name="major_name" lay-verify="required" placeholder="请输入要添加的专业(如软件工程),不可为空" autocomplete="off" class="layui-input">
        </div>
    </div>
    <button type="submit" class="layui-btn" style="margin-top:10px;margin-left:50px;">
        <i class="layui-icon layui-icon-addition">添加专业</i>
    </button>
</form>
</body>
</html>
