<%@ taglib prefix="f" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  Created by IntelliJ IDEA.
  User: phuch
  Date: 11/27/2025
  Time: 9:29 PM
  To change this template use File | Settings | File Templates.
--%>
<!doctype html>
<html lang="en">
<head>
    <title>Work Home</title>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1, shrink-to-fit=no">
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.3.1/css/bootstrap.min.css"
          integrity="sha384-ggOyR0iXCbMQv3Xipma34MD+dH/1fQ784/j6cY/iJTQUOhcWr7x9JvoRxT2MZw1T" crossorigin="anonymous">
</head>
<body>
<div class="container">
    <form method="get">
        <div class="form-group">
            <input type="text" name="searchWorkName"  class="form-control" placeholder="searchWorkName" >
        </div>
        <button type="submit" class="btn btn-primary">Search</button>
    </form>

    <table class="table">
        <thead>
        <tr>
            <th>ID</th>
            <th>Work Name</th>
            <th>Person Name</th>
            <th>Date</th>
            <th>Duration</th>
            <th>Duration Unit</th>
            <th>Working Description</th>
            <th>Working Progress</th>
            <th>Work Image</th>
            <th>Status</th>
            <th>Action</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach items="${workList}" var="work">
            <tr>
                <td>${work.id}</td>
                <td>${work.workingName}</td>
                <td>${work.personName}</td>
                <td>${work.date}</td>
                <td>${work.duration}</td>
                <td>${work.duration_unit}</td>
                <td>${work.workingDescription}</td>
                <td>${work.workingProgress}</td>
                <td><img src="${work.workingImage}" alt="" width="150px" height="150px"></td>
                <td>${work.status}</td>
                <td>
                    <a name="" id="" class="btn btn-primary" href="/update/${work.id}" role="button">Update</a>
                </td>
            </tr>
        </c:forEach>

        </tbody>
    </table>
    <nav aria-label="Page navigation">
        <ul class="pagination">
            <li class="page-item disabled">
                <a class="page-link" href="#" aria-label="Previous">
                    <span aria-hidden="true">&laquo;</span>
                    <span class="sr-only">Previous</span>
                </a>
            </li>
            <c:forEach begin="1" end="${totalPage}" var="i">
                <li class="page-item ${(page==i)?"active":""} "><a class="page-link" href="?page=${i}">${i}</a></li>
            </c:forEach>


            <li class="page-item">
                <a class="page-link" href="#" aria-label="Next">
                    <span aria-hidden="true">&raquo;</span>
                    <span class="sr-only">Next</span>
                </a>
            </li>
        </ul>
    </nav>
    <a name="" id="" class="btn btn-primary" href="add_work" role="button">Add Work</a>
</div>


</body>
</html>

