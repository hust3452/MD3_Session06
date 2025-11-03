<%--
  Created by IntelliJ IDEA.
  User: Nguyen Quang Phu
  Date: 2025/11/03
  Time: 13:51
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<div class="form-container">
    <h1>Sửa Lịch Chiếu</h1>
    <form action="${pageContext.request.contextPath}/schedulesEdit" method="post">
        <label for="movieTitle">Tiêu Đề Phim:</label>
        <input type="text" id="movieTitle" name="movieTitle" value="${schedual.movieTitle}" required>
        <label for="showTime">Thời Gian:</label>
        <input type="datetime-local" id="showTime" name="showTime" value="${schedual.showTime}" required>
        <label for="screenRoomId">Phòng Chiếu:</label>
        <input type="number" id="screenRoomId" name="screenRoomId" value="${schedual.screenRoomId}" required>
        <label for="availableSeats">Số Ghế Có Sẵn:</label>
        <input type="number" id="availableSeats" name="availableSeats" value="${schedual.avalableSeats}" required>
        <label for="format">Định Dạng:</label>
        <select id="format" name="format" required>
            <option value="2D" ${schedual.format == '2D' ? 'selected' : ''}>2D</option>
            <option value="3D" ${schedual.format == '3D' ? 'selected' : ''}>3D</option>
        </select>
        <button type="submit">Cập Nhật Lịch Chiếu</button>
        <div class="error">${error}</div>
    </form>
</div>

</body>
</html>
