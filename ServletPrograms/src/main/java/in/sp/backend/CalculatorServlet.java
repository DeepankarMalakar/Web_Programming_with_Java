package in.sp.backend;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class CalculatorServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        try {
            int num1 = Integer.parseInt(req.getParameter("num1"));
            int num2 = Integer.parseInt(req.getParameter("num2"));
            String op = req.getParameter("op");

            int result = 0;
            switch (op) {
                case "add": result = num1 + num2; break;
                case "sub": result = num1 - num2; break;
                case "mul": result = num1 * num2; break;
                case "div": 
                    if (num2 != 0) result = num1 / num2;
                    else out.println("<h2>Error: Cannot divide by zero!</h2>");
                    break;
            }

            out.println("<h2>Result: " + result + "</h2>");
        } catch (NumberFormatException e) {
            out.println("<h2>Error: Please enter valid numbers.</h2>");
        }

        out.close();
    }
}
