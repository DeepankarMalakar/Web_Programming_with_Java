package in.sp.backend;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class LoginServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String username = req.getParameter("username");
        String password = req.getParameter("password");

        if ("Servlet".equals(password)) {
            // ✅ Forward to WelcomeServlet
            RequestDispatcher rd = req.getRequestDispatcher("WelcomeServlet");
            rd.forward(req, resp);
        } else {
            // ❌ Stay on index.html and show error
            PrintWriter out = resp.getWriter();
            out.println("<p style='color:red;'>Login Failed! Wrong password.</p>");
            RequestDispatcher rd = req.getRequestDispatcher("index.html");
            rd.include(req, resp); // include index page again
        }
    }
}
