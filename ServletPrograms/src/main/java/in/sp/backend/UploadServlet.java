package in.sp.backend;

import java.io.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.http.*;

@MultipartConfig
public class UploadServlet extends HttpServlet {

    private static final String UPLOAD_DIR = "uploads";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        // Show an upload form if accessed via GET
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();
        out.println("<h2>Upload File</h2>");
        out.println("<form method='post' action='UploadServlet' enctype='multipart/form-data'>");
        out.println("Select File: <input type='file' name='file'><br><br>");
        out.println("<input type='submit' value='Upload'>");
        out.println("</form>");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        Part filePart = req.getPart("file");
        String fileName = filePart.getSubmittedFileName();

        String uploadPath = getServletContext().getRealPath("") + File.separator + UPLOAD_DIR;
        File uploadDir = new File(uploadPath);
        if (!uploadDir.exists()) uploadDir.mkdir();

        filePart.write(uploadPath + File.separator + fileName);

        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();
        out.println("<h3>File uploaded successfully: " + fileName + "</h3>");
        out.println("<a href='DownloadServlet?file=" + fileName + "'>Download " + fileName + "</a>");
    }
}
