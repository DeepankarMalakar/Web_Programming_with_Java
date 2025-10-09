<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.Date" %>

<%
    // --- Get the name from the form (if submitted) ---
    String name = request.getParameter("username");

    // --- Use the implicit session object provided by JSP ---
    if (name != null && !name.trim().isEmpty()) {
        session.setAttribute("username", name);
        session.setAttribute("startTime", new Date());
    }

    // --- Retrieve session attributes ---
    String userName = (String) session.getAttribute("username");
    Date startTime = (Date) session.getAttribute("startTime");

    // --- If session expired or user opened this page directly, redirect back ---
    if (userName == null) {
        response.sendRedirect("index.jsp");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
    <title>Welcome Page</title>
    <style>
        body { font-family: Arial; }
        .top-right { text-align: right; margin: 10px; }
        .center { text-align: center; margin-top: 100px; }
        input[type=submit] {
            padding: 8px 16px;
            font-size: 16px;
            border-radius: 8px;
            border: 1px solid #555;
            cursor: pointer;
        }
    </style>
</head>
<body>
    <div class="top-right">
        <strong>Start Time:</strong> <%= startTime %>
    </div>

    <div class="center">
        <h2>Hello, <%= userName %> 👋</h2>
        <form action="logout.jsp" method="post">
            <input type="submit" value="Logout"/>
        </form>
    </div>
</body>
</html>
