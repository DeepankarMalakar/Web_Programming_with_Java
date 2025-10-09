<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Login Page</title>
</head>
<body style="font-family: Arial; text-align:center; margin-top:100px;">
    <h2>Enter Your Name</h2>
    <form action="welcome.jsp" method="post">
        <input type="text" name="username" required placeholder="Enter name here"/>
        <br><br>
        <input type="submit" value="Submit"/>
    </form>
</body>
</html>