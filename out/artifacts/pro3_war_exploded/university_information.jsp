<%--
  Created by IntelliJ IDEA.
  User: 大唐
  Date: 2023/7/16
  Time: 14:39
  To change this template use File | Settings | File Templates.
--%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>大学信息</title>
    <link rel="stylesheet" href="layui-v2.8.4/layui/css/layui.css">
    <script src="layui-v2.8.4/layui/layui.js" type="text/javascript" charset="UTF-8"></script>
    <script>
        function submitForm() {
            var result = confirm("确认要添加吗？")
            if(result){
                document.getElementById("addForm").submit();
            }
        }
    </script>
</head>
<body>
<button type="button" class="layui-btn">
    <a href="home.jsp"> <i class="layui-icon layui-icon-left"></i>
    返回</a>
</button>
<c:if test="${user.manager_or_not==1}">
    <div class="layui-row" style="margin-top:20px">
        <div class="layui-col-xs2">
            <div class="grid-demo grid-demo-bg1">
                <button class="layui-btn" style="margin-top:10px;">
                    <i class="layui-icon ">
                       管理员可进行的信息管理：
                    </i>
                </button>
            </div>
        </div>
        <div class="layui-col-xs2">
            <div class="grid-demo grid-demo-bg1">
                <button  class="layui-btn" style="margin-top:10px;">
                    <i class="layui-icon layui-icon-edit">
                        <a href="university.jsp">大学信息</a>
                    </i>
                </button>
            </div>
        </div>
        <div class="layui-col-xs2">
            <div class="grid-demo grid-demo-bg1">
                <button  class="layui-btn" style="margin-top:10px;">
                    <i class="layui-icon layui-icon-edit">
                        <a href="province.jsp">省份信息</a>
                    </i>
                </button>
            </div>
        </div>
        <div class="layui-col-xs2">
            <div class="grid-demo grid-demo-bg1">
                <button  class="layui-btn" style="margin-top:10px;">
                    <i class="layui-icon layui-icon-edit">
                        <a href="major.jsp">专业信息</a>
                    </i>
                </button>
            </div>
        </div>
        <div class="layui-col-xs2">
            <div class="grid-demo grid-demo-bg1">
                <button class="layui-btn" style="margin-top:10px;">
                    <i class="layui-icon layui-icon-edit">
                        <a href="universityscoreline.jsp">省份录取信息</a>
                    </i>
                </button>
            </div>
        </div>
        <div class="layui-col-xs2">
            <div class="grid-demo grid-demo-bg1">
                <button class="layui-btn" style="margin-top:10px;">
                    <i class="layui-icon layui-icon-edit">
                        <a href="majorscoreline.jsp">专业录取信息</a>
                    </i>
                </button>
            </div>
        </div>
    </div>
</c:if>


<button class="layui-btn" style="margin-top:;">
    <i class="layui-icon ">
       信息查询：
    </i>
</button>
<form  action="/search" method="post">
    <div class="layui-form">
        <select lay-search="" lay-filter="demo-select-filter"name="university_name">
            <option value="">请输入或选择大学</option>
            <c:forEach items="${universityList}" var="university">
                <option value="${university.university_name}">${university.university_name}</option>
            </c:forEach>
        </select>
        <select lay-search="" lay-filter="demo-select-filter"name="province_name">
            <option value="">请输入或选择省市</option>
            <c:forEach items="${provinceList}" var="province">
                <option value="${province.province_name}">${province.province_name}</option>
            </c:forEach>
        </select>
        <select lay-search="" lay-filter="demo-select-filter"name="major_name">
            <option value="">请输入或选择专业</option>
            <c:forEach items="${majorList}" var="major">
              <option value="${major.major_name}">${major.major_name}</option>
            </c:forEach>
        </select>
    </div>
    <button type="submit" class="layui-btn" style="margin-top:10px;">
        <i class="layui-icon layui-icon-search">搜索</i>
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
            <th>省份名</th>
            <th>大学在该省份的最低分数线</th>
            <th>大学在该省份的最低位次</th>
            <th>专业名</th>
            <th>专业招生人数</th>
            <th>该专业该省份分数线</th>
            <th>该专业该省份收分排名</th>
        </tr>
        <c:forEach items="${wholeList}" var="whole">
            <tr>
                <td>${whole.university_name}</td>
                <td>${whole.university_location}</td>
                <td>${whole.people_ratio}</td>
                <td>${whole.province_name}</td>
                <td>${whole.minimum_score_line}</td>
                <td>${whole.lowest_rank}</td>
                <td>${whole.major_name}</td>
                <td>${whole.enrollment_num}</td>
                <td>${whole.score_line}</td>
                <td>${whole.score_rank}</td>
            </tr>
        </c:forEach>
    </table>
</div>
<c:if test="${user.manager_or_not==1}">

    <button class="layui-btn" style="margin-top:100px;">
        <i class="layui-icon ">
            信息添加：
        </i>
    </button>
    <form class="layui-form"id="addForm" action="/add" method="post">
    <div class="layui-form-item">
    <label class="layui-form-label">大学名</label>
    <div class="layui-input-block">
    <input type="text" name="university_name" lay-verify="required" placeholder="请输入要添加的大学名(如四川大学),不可为空" autocomplete="off" class="layui-input">
    </div>
    </div>
    <div class="layui-form-item">
    <label class="layui-form-label">所处省市</label>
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
    <div class="layui-form-item">
    <label class="layui-form-label">招生省市</label>
    <div class="layui-input-block">
    <input type="text" name="province_name" lay-verify="required" placeholder="请输入要添加的招生省市(如四川省),不可为空" autocomplete="off" class="layui-input">
    </div>
    </div>
    <div class="layui-form-item">
    <label class="layui-form-label">省分数线</label>
    <div class="layui-input-block">
    <input type="text" name="minimum_score_line" lay-verify="required" placeholder="请输入要添加的大学该省的最低招生分数线(如642),不可为空" autocomplete="off" class="layui-input">
    </div>
    </div>
    <div class="layui-form-item">
    <label class="layui-form-label">省位次</label>
    <div class="layui-input-block">
    <input type="text" name="lowest_rank" lay-verify="required" placeholder="请输入要添加的大学在该省的最低招生位次（如5000）,不可为空" autocomplete="off" class="layui-input">
    </div>
    </div>
    <div class="layui-form-item">
    <label class="layui-form-label">专业名</label>
    <div class="layui-input-block">
    <input type="text" name="major_name" lay-verify="required" placeholder="请输入要添加的专业(如软件工程),不可为空" autocomplete="off" class="layui-input">
    </div>
    </div>
    <div class="layui-form-item">
    <label class="layui-form-label">分数线</label>
    <div class="layui-input-block">
    <input type="text" name="score_line" lay-verify="required" placeholder="请输入要添加的大学该专业在该省的招生分数线(如642),不可为空" autocomplete="off" class="layui-input">
    </div>
    </div>
    <div class="layui-form-item">
    <label class="layui-form-label">位次</label>
    <div class="layui-input-block">
    <input type="text" name="score_rank" lay-verify="required" placeholder="请输入要添加的大学该专业在该省的招生位次（如5000）,不可为空" autocomplete="off" class="layui-input">
    </div>
    </div>
    <div class="layui-form-item">
    <label class="layui-form-label">人数</label>
    <div class="layui-input-block">
    <input type="text" name="enrollment_num" lay-verify="required" placeholder="请输入要添加的大学该专业在该省的招生人数（如20),不可为空" autocomplete="off" class="layui-input">
    </div>
    </div>
    <button type="button" onclick="submitForm()" class="layui-btn" style="">
    <i class="layui-icon layui-icon-addition">添加信息</i>
    </button>
    </form>




</c:if>
</body>
</html>
