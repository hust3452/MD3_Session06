<%--
  Created by IntelliJ IDEA.
  User: Nguyen Quang Phu
  Date: 2025/11/02
  Time: 14:28
  To change this template use File | Settings | File Templates.
--%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<style>
    body {
        font-family: Arial, sans-serif;
        background-color: #f4f4f4;
        margin: 0;
        padding: 20px;
    }
    h1 {
        text-align: center;
        color: #333;
    }
    .grid-container {
        display: flex;
        justify-content: center;
        align-items: center;
        flex-wrap: wrap;
        gap: 20px;
        margin-top: 50px;
    }
    .item {
        width: 20%;
        background: #fff;
        border-radius: 8px;
        padding: 15px;
        box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
        text-align: center;
    }
    .item h3 {
        margin: 10px 0;
        color: #007bff;
    }
    .item a {
        color: #007bff;
        text-decoration: none;
    }
    .item a:hover {
        text-decoration: underline;
    }
</style>
<head>
    <title>Title</title>
</head>
<body>
<h1>List Of Film</h1>
<div class="grid-container">
    <c:forEach items="${films}" var="film">
        <div class="item">
            <h3>${film.title}</h3>
            <p>Director:${film.director}</p>
            <p>Genre:${film.genre}</p>
            <a href="/filmDetail?filmId=${film.filmId}">Detail Check</a>
        </div>
    </c:forEach>
</div>

</body>
</html>