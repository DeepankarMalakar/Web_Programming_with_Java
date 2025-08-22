package in.sp.backend;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class SessionDestroyServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        // ✅ Invalidate session
        HttpSession session = req.getSession(false); // false = don't create new session
        if (session != null) {
            session.invalidate();
            out.println("<h2>Session destroyed successfully. You are logged out!</h2>");
        } else {
            out.println("<h2>No active session found.</h2>");
        }

        out.println("<a href='SessionDemoServlet'>Go back to Session Demo</a>");
        out.close();
    }
}
