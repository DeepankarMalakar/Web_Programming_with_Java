
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/AuthorizeServlet")
public class AuthorizeServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String name = request.getParameter("name");
        String ageStr = request.getParameter("age");
        response.setContentType("text/html; charset=UTF-8");
        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head><title>Authorization Result</title></head>");
        out.println("<body>");
        try {
            int age = Integer.parseInt(ageStr);
            if (age < 18) {
                out.println("<h2>Hello " + name + ", you are not authorized to visit the site.</h2>");
            } else {
                out.println("<h2>Welcome " + name + " to this site.</h2>");
            }
        } catch (NumberFormatException e) {
            out.println("<h2>Invalid age entered. Please enter a valid number.</h2>");
        }
        out.println("</body>");
        out.println("</html>");
        out.close();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }
}
