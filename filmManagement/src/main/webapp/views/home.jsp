<%--
  Created by IntelliJ IDEA.
  User: Nguyen Quang Phu
  Date: 2025/11/01
  Time: 10:05
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<style>
    body {
        font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
        background-color: #f9f9f9;
        margin: 30px;
    }

    h1 {
        text-align: center;
        color: #333;
        margin-bottom: 40px;
    }

    table {
        width: 100%;
        border-collapse: collapse;
        background-color: #fff;
        box-shadow: 0 0 10px rgba(0, 0, 0, 0.1);
    }

    th, td {
        padding: 12px 15px;
        border: 1px solid #ddd;
        text-align: center;
    }

    th {
        background-color: #007bff;
        color: white;
        font-weight: bold;
    }

    tr:nth-child(even) {
        background-color: #f2f2f2;
    }

    tr:hover {
        background-color: #e6f7ff;
    }

    a {
        display: inline-block;
        margin: 5px;
        padding: 6px 12px;
        background-color: #28a745;
        color: white;
        text-decoration: none;
        border-radius: 4px;
        transition: background-color 0.3s ease;
    }

    a:hover {
        background-color: #218838;
    }
</style>
<head>
    <title>Title</title>
</head>
<body>
<h1>Film List Manegement</h1>
<table>
    <thead>
    <tr>
        <th>Film ID</th>
        <th>Title</th>
        <th>Director</th>
        <th>Genre</th>
        <th>Description</th>
        <th>Duration</th>
        <th>Language</th>
        <th>Action</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach items="${filmList}" var="film" varStatus="loop">
        <tr>
            <td>${film.filmId}</td>
            <td>${film.title}</td>
            <td>${film.director}</td>
            <td>${film.genre}</td>
            <td>${film.description}</td>
            <td>${film.duration}</td>
            <td>${film.language}</td>
            <td>
                <a href="<%=request.getContextPath()%>/initUpdate?filmId=${film.filmId}">Update</a>
                <a href="<%=request.getContextPath()%>/delete?filmId=${film.filmId}">Delete</a>
            </td>
        </tr>
    </c:forEach>
    </tbody>
</table>
<a href="<%=request.getContextPath()%>/initAddFilm">Add New Film</a>
<a href="<%=request.getContextPath()%>/initfilmList">List Film Check</a>
</body>
</html>
