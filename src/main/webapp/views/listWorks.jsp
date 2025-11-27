<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  Created by IntelliJ IDEA.
  User: Sora_Windows
  Date: 11/27/2025
  Time: 8:57 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>List Works</title>
</head>
<body>
<h1>Danh sách công việc</h1>
<form>
    <input type="text" name="name" placeholder="Nhập tên công việc...">
    <button type="submit">Tìm Kiếm</button>
</form>



<a href="<%=request.getContextPath()%>/workingManagerController/addInit">Thêm mới...</a>
<br>
<table border="1">
    <thead>
    <tr>
        <th>STT</th>
        <th>Mã Quản Lý</th>
        <th>Tên Công Việc</th>
        <th>Người Thực Hiện</th>
        <th>Ngày Bắt Đầu</th>
        <th>Thời Gian Thực Hiện</th>
        <th>Đơn vị tính</th>
        <th>Mô Tả Công Việc</th>
        <th>Tiến Độ Công Việc</th>
        <th>Hình Ảnh Công Việc</th>
        <th>Trạng Thái/th>
        <th>Action</th>
    </tr>
    </thead>

    <tbody>
    <c:forEach items="${listWorks}" var="Work" varStatus="loop">
        <tr>
            <td>${loop.index+1}</td>
            <td>${Work.manageId}</td>
            <td>${Work.workingName}</td>
            <td>${Work.personName}</td>
            <td>${Work.startDate}</td>
            <td>${Work.duration}</td>
            <td>${Work.durationUnit}</td>
            <td>${Work.workingDescription}</td>
            <td>${Work.workingProgress}</td>
            <td><img src="${Work.workingImages}" alt="${Work.workingName}" height="50px" width="50px"></td>
            <td>${Work.status}</td>
            <td><a href="<%=request.getContextPath()%>/workingManagerController/editInit?manageId=${Work.manageId}">Sửa</a></td>
        </tr>

    </c:forEach>
    </tbody>
</table>

</body>
</html>
