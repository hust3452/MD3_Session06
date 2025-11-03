<%--
  Created by IntelliJ IDEA.
  User: Nguyen Quang Phu
  Date: 2025/10/31
  Time: 21:49
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<h2>Login Form</h2>
<form action="/login" method="post">
    <label for="username">User Name</label>
    <input id="username" name="username">
    <label for="password">PassWord</label>
    <input id="password" name="password">
    <input type="submit" value="Submit">
</form>
</body>
</html>
