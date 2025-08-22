package in.sp.backend;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class SessionDemoServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        // ✅ Create/Retrieve session
        HttpSession session = req.getSession();

        // ✅ Check if first visit
        Integer visitCount = (Integer) session.getAttribute("visitCount");

        if (visitCount == null) {
            visitCount = 1;
            out.println("<h2>Welcome! This is your first visit.</h2>");
        } else {
            visitCount++;
            out.println("<h2>Welcome back! You have visited this page " + visitCount + " times.</h2>");
        }

        // ✅ Store updated count in session
        session.setAttribute("visitCount", visitCount);

        // ✅ Show session details
        out.println("<p>Session ID: " + session.getId() + "</p>");
        out.println("<p>Is New: " + session.isNew() + "</p>");

        // ✅ Link to destroy session
        out.println("<a href='SessionDestroyServlet'>Click here to logout (destroy session)</a>");

        out.close();
    }
}
