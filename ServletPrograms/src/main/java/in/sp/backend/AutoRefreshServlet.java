package in.sp.backend;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class AutoRefreshServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html");

        // Auto-refresh after every 5 seconds
        resp.setHeader("Refresh", "5");

        PrintWriter out = resp.getWriter();

        Date date = new Date();

        out.println("<h2>Auto Refresh Page Example</h2>");
        out.println("<p>Current Time: " + date.toString() + "</p>");
        out.println("<p>(This page refreshes every 5 seconds)</p>");

        out.close();
    }
}