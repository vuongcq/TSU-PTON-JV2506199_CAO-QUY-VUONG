<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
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
    <title>Edit Work</title>
</head>
<body>
<h1>Sửa Công Viêệc</h1>
<form:form modelAttribute="workManagerDTO" action="${pageContext.request.contextPath}/workingManagerController/edit"
method="post" enctype="multipart/form-data">
    <form:label path="manageId">Mã Quản Lý</form:label>
    <form:input path="manageId" readonly="true"/>
    <br>

    <form:label path="workingName">Tên Công Việc</form:label>
    <form:input path="workingName"/>
    <br>
    <form:errors path="workingName" cssClass="cssError"/>
    <br>


    <form:label path="personName">Người Thực Hiện</form:label>
    <form:input path="personName"/>
    <br>
    <form:errors path="personName" cssClass="cssError"/>
    <br>

    <form:label path="startDate">Ngày Bắt Đầu</form:label>
    <form:input path="startDate" type="date"/>
    <br>
    <form:errors path="startDate" cssClass="cssError"/>
    <br>

    <form:label path="duration">Thời Gian Thực Hiện</form:label>
    <form:input path="duration"/>
    <br>
    <form:errors path="duration" cssClass="cssError"/>
    <br>

    <form:label path="durationUnit">Đơn Vị Tính</form:label>
    <form:input path="durationUnit"/>
    <br>
    <form:errors path="durationUnit" cssClass="cssError"/>
    <br>

    <form:label path="workingDescription">Mô Tả Công Việc</form:label>
    <form:input path="workingDescription"/>
    <br>
    <form:errors path="workingDescription" cssClass="cssError"/>
    <br>

    <form:label path="workingProgress">Tiến Độ Công Việc</form:label>
    <form:input path="workingProgress"/>
    <br>
    <form:errors path="workingProgress" cssClass="cssError"/>
    <br>

    <form:label path="workingImageFile">Hình Ảnh Công Việc</form:label>
    <form:input path="workingImageFile" type="file"/>
    <br>
    <form:errors path="workingImageFile" cssClass="cssError"/>
    <br>

    <form:label path="status">Trạng Thái</form:label>
    <form:input path="status"/>
    <br>
    <form:errors path="status" cssClass="cssError"/>
    <br>

    <button type="submit">Cập Nhật</button>

</form:form>
</body>
</html>
