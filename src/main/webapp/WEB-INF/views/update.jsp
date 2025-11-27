<%--
  Created by IntelliJ IDEA.
  User: phuch
  Date: 11/27/2025
  Time: 9:33 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ taglib prefix="f" uri="http://www.springframework.org/tags/form" %>
<%--
  Created by IntelliJ IDEA.
  User: phuch
  Date: 11/27/2025
  Time: 9:29 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!doctype html>
<html lang="en">
<head>
    <title>Work Home</title>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1, shrink-to-fit=no">
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.3.1/css/bootstrap.min.css"
          integrity="sha384-ggOyR0iXCbMQv3Xipma34MD+dH/1fQ784/j6cY/iJTQUOhcWr7x9JvoRxT2MZw1T" crossorigin="anonymous">
    <style>
        .errorCss{
            color: red;
        }
    </style>
</head>
<body>
<div class="container">
    <f:form method="post" modelAttribute="workDto" enctype="multipart/form-data" action="${pageContext.request.contextPath}/update">
        <div class="form-group">
            <f:hidden path="id" class="form-control" />
        </div>
        <div class="form-group">
            <label for="">workingName</label>
            <f:input path="workingName" class="form-control" />
            <f:errors path="workingName" class="errorCss"/>
        </div>
        <div class="form-group">
            <label for="">personName</label>
            <f:input path="personName" class="form-control" />
            <f:errors path="personName" class="errorCss"/>
        </div>
        <div class="form-group">
            <label for="">date</label>
            <f:input path="date" type="date" class="form-control" />
            <f:errors path="date" class="errorCss"/>
        </div>
        <div class="form-group">
            <label for="">duration</label>
            <f:input path="duration" class="form-control" />
            <f:errors path="duration" class="errorCss"/>
        </div>
        <div class="form-group">
            <label for="">duration_unit</label>
            <f:input path="duration_unit" class="form-control" />
            <f:errors path="duration_unit" class="errorCss"/>
        </div>
        <div class="form-group">
            <label for="">workingDescription</label>
            <f:input path="workingDescription" class="form-control" />
            <f:errors path="workingDescription" class="errorCss"/>
        </div>
        <div class="form-group">
            <label for="">workingProgress</label>
            <f:input path="workingProgress" class="form-control" />
            <f:errors path="workingProgress" class="errorCss"/>
        </div>
        <div class="form-group">
            <label for="">workingImage</label>
            <f:input path="workingImage"  type="file" class="form-control" />
            <f:errors path="workingImage" class="errorCss"/>
        </div>
        <div class="form-group">
            <label for="">status</label>
            <f:select path="status">
                <f:options items="${statusList}"/>
            </f:select>
        </div>
        <button type="submit" class="btn btn-primary">Update</button>
    </f:form>
</div>
</body>
</html>


