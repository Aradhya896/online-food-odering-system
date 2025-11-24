<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<html><head><title>Login</title></head>
<body>
<h2>Login</h2>
<c:if test="${not empty error}">
    <p style="color:red">${error}</p>
</c:if>
<form method="post" action="login">
    Username: <input name="username" /><br/>
    Password: <input name="password" type="password"/><br/>
    <button type="submit">Login</button>
</form>
</body></html>
