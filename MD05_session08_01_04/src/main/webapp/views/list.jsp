
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>

<html>
<head>
    <title>List student</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 20px;
            background-color: #f8f8f8;
        }

        #container {
            width: 100%;
            height: 100%;
            text-align: center;
        }

        h1 {
            color: #d57777;
            margin-bottom: 30px;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            background-color: #ffffff;
        }

        th, td {
            padding: 12px 15px;
            border: 1px solid #ddd;
            text-align: center;
        }

        th {
            background-color: #f2f2f2;
            font-weight: bold;
        }

        tr:nth-child(even) {
            background-color: #f9f9f9;
        }

        tr:hover {
            background-color: #f1f1f1;
        }

        a {
            text-decoration: none; /* ❌ Xóa gạch chân */
            color: #007bff;         /* ✅ Màu xanh giống Bootstrap */
            margin: 0 5px;
        }

        a:hover {
            text-decoration: underline; /* ✅ Gạch chân khi hover */
            color: #0056b3;
        }

        .add-button {
            display: inline-block;
            margin-top: 20px;
            padding: 10px 20px;
            background-color: #28a745;
            color: white;
            border-radius: 4px;
            font-size: 16px;
            text-decoration: none;
        }

        .add-button:hover {
            background-color: #218838;
        }
        .btn-update {
            color: #0a7cff;
            text-decoration: none;
            font-weight: bold;
        }

        .btn-update:hover {
            text-decoration: underline;
            color: #0056b3;
        }

        /* Liên kết xóa */
        .btn-delete {
            color: #ff3b3b;
            text-decoration: none;
            font-weight: bold;
        }

        .btn-delete:hover {
            text-decoration: underline;
            color: #cc0000;
        }
    </style>
</head>
<body>
<div id="container">
    <h1>List of Students</h1>
    <p style="color: #cc0000;font-size: 14px">${msg}</p>
    <table>
        <thead>
        <tr>
            <th>No</th>
            <th>ID</th>
            <th>Name</th>
            <th>Email</th>
            <th>DOB</th>
<%--            <th>IMG</th>--%>
            <th>Thao Tác</th>
        </tr>
        </thead>

      <c:forEach var="student" varStatus="loop" items="${students}">
          <tr>
              <th>${loop.index + 1}</th>
              <td>${student.id}</td>
              <td>${student.name}</td>
              <td>${student.email}</td>
              <td>${student.dateOfBirth}</td>
<%--              <td>${student.imgUrl}</td>--%>
              <td>
                  <a href="${pageContext.request.contextPath}/student/edit/${student.id}" class="btn-update" >Edit</a>
                  <a href="${pageContext.request.contextPath}/student/delete/${student.id}" class="btn-delete" onclick="return confirm('ban co muon xoa?')">Delete</a>

              </td>
          </tr>
      </c:forEach>

    </table>
    <a href=${pageContext.request.contextPath}/add class="add-button">Add student</a>
</div>
</body>
</html>
