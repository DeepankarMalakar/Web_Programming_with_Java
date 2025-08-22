package in.sp.backend;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.regex.Pattern;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class RegisterServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        // Collect form values
        String fname = req.getParameter("fname");
        String mname = req.getParameter("mname");
        String lname = req.getParameter("lname");
        String login = req.getParameter("login");
        String password = req.getParameter("password");
        String cpassword = req.getParameter("cpassword");
        String location = req.getParameter("location");
        String education = req.getParameter("education");
        String phone = req.getParameter("phone");

        // Check required fields
        if (isEmpty(fname) || isEmpty(lname) || isEmpty(login) || isEmpty(password) || isEmpty(cpassword)) {
            out.println("<h2 style='color:red;'>Error: Required fields are missing!</h2>");
            return;
        }

        // Name validation
        if (!isAlphabetic(fname) || (!isEmpty(mname) && !isAlphabetic(mname)) || !isAlphabetic(lname)) {
            out.println("<h2 style='color:red;'>Error: Name fields must contain only alphabets.</h2>");
            return;
        }

        // Passwords match check
        if (!password.equals(cpassword)) {
            out.println("<h2 style='color:red;'>Error: Password and Confirm Password do not match.</h2>");
            return;
        }

        // Password strength check
        if (!isValidPassword(password)) {
            out.println("<h2 style='color:red;'>Error: Password must contain alphabets, at least one number, one special character and minimum 6 characters.</h2>");
            return;
        }

        // Success
        out.println("<h2 style='color:green;'>✅ Registration Successful!</h2>");
        out.println("<p>Welcome, " + fname + " " + lname + "!</p>");
        out.println("<p>Your login is: " + login + "</p>");
    }

    // Fix 405 error → support GET also
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        doPost(req, resp);
    }

    // Utility methods
    private boolean isEmpty(String str) {
        return (str == null || str.trim().isEmpty());
    }

    private boolean isAlphabetic(String str) {
        return Pattern.matches("[a-zA-Z]+", str);
    }

    private boolean isValidPassword(String password) {
        return password.length() >= 6 &&
               Pattern.matches(".*[a-zA-Z].*", password) &&
               Pattern.matches(".*[0-9].*", password) &&
               Pattern.matches(".*[!@#$%^&*()].*", password);
    }
}