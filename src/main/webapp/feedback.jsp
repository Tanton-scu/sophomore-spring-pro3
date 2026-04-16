<%--
  Created by IntelliJ IDEA.
  User: 大唐
  Date: 2023/7/16
  Time: 14:58
  To change this template use File | Settings | File Templates.
--%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>意见反馈</title>
    <link rel="stylesheet" href="layui-v2.8.4/layui/css/layui.css">
    <script src="layui-v2.8.4/layui/layui.js" type="text/javascript" charset="UTF-8"></script>
</head>
<body>
<button type="button" class="layui-btn">
    <a href="home.jsp"> <i class="layui-icon layui-icon-left"></i>
        返回</a>
</button>
<c:if test="${user.manager_or_not !=1}">

<form action="/feedback" method="post"style="margin-top:20px;">
    <div class="layui-form-item">
        <div class="layui-input-group">
            <div class="layui-input-split layui-input-prefix">
                反馈人账号
            </div>
            <input disabled type="text" placeholder="${user.account}" class="layui-input">
        </div>
    </div>
    <div class="layui-form-item">
        <div class="layui-input-group">
            <div class="layui-input-split layui-input-prefix">
                反馈内容
            </div>
            <input type="text"name="feedback_content" placeholder="请输入反馈内容" class="layui-input">
        </div>
    </div>
    <button type="submit" class="layui-btn">
       反馈
    </button>
</form>
</c:if>

<form action="/showFeedback" method="post"style="margin-top:20px">
    <button type="submit" class="layui-btn">
        查看所有反馈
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
            <th>反馈用户账号</th>
            <th>反馈内容</th>
            <th>反馈处理</th>
            <th>处理人账号</th>
<c:if test="${user.manager_or_not ==1}">
            <th>回复内容</th>
            <th></th>
</c:if>
            <%--<c:if test="${num > 0}">--%>
                <%--数值大于0--%>
            <%--</c:if>--%>
            <%--<c:if test="${num <= 0}">--%>
                <%--数值不大于0--%>
            <%--</c:if>--%>
        </tr>
        <c:forEach items="${feedbackList}" var="feedback">
            <tr>
                <td>${feedback.code}</td>
                <td>${feedback.userAccount}</td>
                <td>${feedback.feedback_content}</td>
                <td>${feedback.feedback_respond}</td>
                <td>${feedback.managerAccount}</td>
                <c:if test="${user.manager_or_not ==1}">
                <form action="/handleFeedback" method="post">
                <td>
                    <div class="layui-form-item">
                        <div class="layui-input-group">
                            <input type="text"name="feedback_respond" placeholder="请输入回复内容" class="layui-input">
                        </div>
                    </div>
                </td>
                    <input type="text" name="code"value="${feedback.code}" style="display:none">
                <td>
                    <button type="submit"class="layui-btn layui-btn-fluid" lay-submit lay-filter="demo-css-submit">处理反馈</button>
                </td>
                </form>
                </c:if>
            </tr>
        </c:forEach>
    </table>
</div>
</body>
</html>
