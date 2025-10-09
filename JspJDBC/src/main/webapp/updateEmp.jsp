<%@ page import="java.sql.*" %>
<%
String empid = request.getParameter("empid");
String name = request.getParameter("name");
String age = request.getParameter("age");
String desg = request.getParameter("desg");
String salary = request.getParameter("salary");

String message = "";

Connection conn = null;
PreparedStatement ps = null;

try {
    Class.forName("com.mysql.cj.jdbc.Driver");
    conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/your_database", "root", ""); // <-- set your DB name, user, pass

    String sql = "UPDATE employee SET name=?, age=?, desg=?, salary=? WHERE empid=?";
    ps = conn.prepareStatement(sql);
    ps.setString(1, name);
    ps.setInt(2, Integer.parseInt(age));
    ps.setString(3, desg);
    ps.setDouble(4, Double.parseDouble(salary));
    ps.setString(5, empid);

    int i = ps.executeUpdate();
    if (i > 0) {
        message = "Updating Success";
    } else {
        message = "Updating Error";
    }
} catch(Exception e) {
    message = "Updating Error";
} finally {
    try { if (ps != null) ps.close(); } catch(Exception e) {}
    try { if (conn != null) conn.close(); } catch(Exception e) {}
}
%>
<!DOCTYPE html>
<html>
<head>
    <title>Update Result</title>
</head>
<body>
    <h2><%=message%></h2>
</body>
</html>
