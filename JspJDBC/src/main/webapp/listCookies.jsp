<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<%@ page import="jakarta.servlet.http.Cookie, java.util.Arrays" %>
<%
    // Get cookies from request
    Cookie[] cookies = request.getCookies();
%>
<!DOCTYPE html>
<html>
<head>
    <title>List of Cookies</title>
    <style>
        body { font-family: Arial; padding: 24px; }
        table { border-collapse: collapse; width: 100%; max-width: 900px; margin: 20px auto; }
        th, td { border: 1px solid #ddd; padding: 10px; text-align: left; }
        th { background: #f4f4f4; }
        .no-cookies { text-align:center; margin-top:60px; color:#555; }
        .back { text-align:center; margin-top:20px; }
        a.button {
            display:inline-block; padding:8px 14px; border-radius:6px; text-decoration:none; background:#2b7cff; color:white;
        }
    </style>
</head>
<body>
    <h2 style="text-align:center;">Cookies stored in your browser for this site</h2>

    <%
        if (cookies == null || cookies.length == 0) {
    %>
        <p class="no-cookies">No cookies found for this site.</p>
    <%
        } else {
    %>
        <table>
            <thead>
                <tr>
                    <th>#</th>
                    <th>Name</th>
                    <th>Value</th>
                    <th>Domain</th>
                    <th>Path</th>
                    <th>Max Age (sec)</th>
                    <th>Secure</th>
                    <th>HttpOnly</th>
                </tr>
            </thead>
            <tbody>
            <%
                int i = 1;
                for (Cookie c : cookies) {
            %>
                <tr>
                    <td><%= i++ %></td>
                    <td><%= c.getName() %></td>
                    <td><%= c.getValue() %></td>
                    <td><%= (c.getDomain()==null ? "-" : c.getDomain()) %></td>
                    <td><%= (c.getPath()==null ? "-" : c.getPath()) %></td>
                    <td><%= c.getMaxAge() %></td>
                    <td><%= c.getSecure() %></td>
                    <td><%= c.isHttpOnly() %></td>
                </tr>
            <%
                } // end for
            %>
            </tbody>
        </table>
    <%
        } // end else
    %>

    <div class="back">
        <a href="index.jsp" class="button">← Back</a>
    </div>
</body>
</html>