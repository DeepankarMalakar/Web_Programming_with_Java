<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.Date" %>

<%
    jakarta.servlet.http.HttpSession sess = request.getSession(false);

    String userName = null;
    Date startTime = null;

    if (sess != null) {
        userName = (String) sess.getAttribute("username");
        startTime = (Date) sess.getAttribute("startTime");
    }

    Date endTime = new Date();

    long hours = 0, minutes = 0, seconds = 0;

    if (startTime != null) {
        long duration = endTime.getTime() - startTime.getTime();
        seconds = (duration / 1000) % 60;
        minutes = (duration / (1000 * 60)) % 60;
        hours = (duration / (1000 * 60 * 60)) % 24;
    }

    if (sess != null) {
        sess.invalidate();
    }
%>

<!DOCTYPE html>
<html>
<head>
    <title>Logout Page</title>
</head>
<body style="font-family: Arial; text-align:center; margin-top:100px;">
    <%
        if (userName != null) {
    %>
        <h2>Thank You, <%= userName %> 🙏</h2>
        <p>You were logged in for 
            <%= hours %> hour(s), 
            <%= minutes %> minute(s), 
            and <%= seconds %> second(s).
        </p>
    <%
        } else {
    %>
        <h2>Session Expired or Not Found</h2>
        <p>Please <a href="index.jsp">login again</a>.</p>
    <%
        }
    %>
</body>
</html>
