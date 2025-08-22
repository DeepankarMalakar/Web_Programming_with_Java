package in.sp.backend;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class HyperlinkServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        // Getting parameter from hyperlink
        String name = req.getParameter("name");

        out.println("<h2>Hello, " + name + "!</h2>");
        out.println("<h3>Successfully communicated from HTML to Servlet via hyperlink.</h3>");

        out.close();
    }
}
