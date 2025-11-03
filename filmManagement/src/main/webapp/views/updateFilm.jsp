<%--
  Created by IntelliJ IDEA.
  User: Nguyen Quang Phu
  Date: 2025/11/01
  Time: 16:05
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<form action="${pageContext.request.contextPath}/update" method="post" >
    <label for="filmId">Film ID</label>
    <input id="filmId" name="filmId" value="${film.filmId}" readonly>
    <label for="title">Title</label>
    <input id="title" name="title" value="${film.title}" >
    <label for="director">Director</label>
    <input id="director" name="director" value="${film.director}" >
    <label for="genre">Genre</label>
    <input id="genre" name="genre" value="${film.genre}" >
    <label for="description">Description</label>
    <input id="description" name="description" value="${film.description}" >
    <label for="duration">Duration</label>
    <input id="duration" name="duration" value="${film.duration}" >
    <label for="language">Language</label>
    <input id="language" name="language" value="${film.language}" >
    <input type="submit">
</form>

</body>
</html>
