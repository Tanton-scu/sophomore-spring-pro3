<%--
  Created by IntelliJ IDEA.
  User: 大唐
  Date: 2023/7/16
  Time: 14:37
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html>
<head>
    <title>基本信息</title>
    <link rel="stylesheet" href="layui-v2.8.4/layui/css/layui.css">

    <script src="layui-v2.8.4/layui/layui.js" type="text/javascript" charset="UTF-8"></script>
    <script>
        function submitForm(account){
            console.log(account);
            var result = confirm("确认要删除吗？");
            if(result){
                document.getElementById("accountParam").value = account;
                document.getElementById("deleteForm").submit();
            }
        }
    </script>
</head>
<body>
<button type="button" class="layui-btn">
    <a href="home.jsp"> <i class="layui-icon layui-icon-left"></i>
        返回</a>
</button>

<form action="/change" method="post" style="margin-top:20px;">
    <div class="layui-form-item">
        <div class="layui-input-group">
            <div class="layui-input-split layui-input-prefix">
                账号
            </div>
            <input disabled type="text" placeholder="${user.account}" class="layui-input">
        </div>
    </div>
    <div class="layui-form-item">
        <div class="layui-input-group">
            <div class="layui-input-split layui-input-prefix">
                密码
            </div>
            <input type="text"name="password" placeholder="${user.password}(可修改) "value="${user.password}" class="layui-input">
        </div>
    </div>
    <c:if test="${user.manager_or_not ==1}">
        <div class="layui-form-item">
            <div class="layui-input-group">
                <div class="layui-input-split layui-input-prefix">
                    是否管理员
                </div>
                <input disabled type="text" placeholder="是" class="layui-input">
            </div>
        </div>
    </c:if>
    <c:if test="${user.manager_or_not !=1}">
        <div class="layui-form-item">
            <div class="layui-input-group">
                <div class="layui-input-split layui-input-prefix">
                    是否为管理员
                </div>
                <input disabled type="text" placeholder="否" class="layui-input">
            </div>
        </div>
            <div class="layui-form">
                <br>
                <select lay-search="" lay-filter="demo-select-filter"name="province_name">
                    <option value="${user.province_name}">${user.province_name}(所在省市)</option>
                    <c:forEach items="${provinceList}" var="province">
                        <option value="${province.province_name}">${province.province_name}</option>
                    </c:forEach>
                </select>
                <br>
                <select lay-search="" lay-filter="demo-select-filter"name="university_name">
                    <option value="${user.university_name}">${user.university_name}(心仪大学)</option>
                    <c:forEach items="${universityList}" var="university">
                        <option value="${university.university_name}">${university.university_name}</option>
                    </c:forEach>
                </select>
            </div>
        <br>
        <div class="layui-form-item">
            <div class="layui-input-group">
                <div class="layui-input-split layui-input-prefix">
                    高考分数
                </div>
                <input type="text"name="score" placeholder="${user.score}(可修改)"value="${user.score}" class="layui-input">
            </div>
        </div>
    </c:if>
    <button type="submit" class="layui-btn" style="margin-top:10px;">
        <i class="layui-icon ">修改</i>
    </button>
</form>
    <c:if test="${user.manager_or_not ==1}">
    <form action="/show" method="post" style="margin-top:100px;">
        <button type="submit" class="layui-btn">
         查看所有用户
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
                    <th>账号</th>
                    <th>心仪大学</th>
                    <th>高考分数</th>
                    <th>所在省份</th>
                    <th></th>
                </tr>
                <c:forEach items="${userList}" var="user">
                    <tr>
                        <c:if test="${user.manager_or_not !=1}">
                        <td>${user.account}</td>
                        <td>${user.university_name}</td>
                        <td>${user.score}</td>
                        <td>${user.province_name}</td>
                            <form action="/delete" id="deleteForm"method="post">
                                <input type="hidden"id="accountParam" name="account"value="">
                                <td>
                                    <button type="button"onclick="submitForm('${user.account}')" class="layui-btn layui-btn-fluid">删除</button>
                                </td>
                            </form>


                        </c:if>
                    </tr>
                </c:forEach>
            </table>
        </div>
    </c:if>
</body>
</html>
