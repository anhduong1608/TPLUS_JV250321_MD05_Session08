<%--
  Created by IntelliJ IDEA.
  User: SONY
  Date: 09/08/2025
  Time: 1:31 CH
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<html>
<head>
    <title>update form</title>
</head>
<body>
<div id="container">
    <h1>update form</h1>
    <h3 style="color: orangered;"> ${msg}</h3>
    <form:form method="POST" action="${pageContext.request.contextPath}/add" modelAttribute="student">
<%--               enctype="multipart/form-data">--%>
        <table>
            <tr>
                <td>ID</td>
                <td><form:input path="id" readonly="true"/></td>
            </tr>
            <tr>
                <td>name</td>
                <td><form:input path="name"/>
                    <form:errors cssStyle="color: #cc0000" path="name"/></td>
            </tr>
            <tr>
                <td>Email</td>
                <td><form:input path="email"/>
                    <form:errors cssStyle="color: #cc0000" path="email"/></td>

            </tr>
            <tr>
                <td>dob</td>
                <td><form:input path="dateOfBirth" type="date"/>
                    <form:errors cssStyle="color: #cc0000" path="dateOfBirth"/></td>
            </tr>
<%--            <tr>--%>
<%--                <td>IMG</td>--%>
<%--                <td><form:input path="imgUrl"/>--%>
<%--                    <form:errors cssStyle="color: #cc0000" path="imgUrl"/></td>--%>
<%--            </tr>--%>

        </table>
        <input type="submit" value="update"/>
        <input type="reset" value="cancel"/>

    </form:form>
</div>
</body>
</html>