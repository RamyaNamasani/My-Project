
package com.fileUpload;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;

@WebServlet("/upload")
@MultipartConfig
public class UploadServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        Part filePart = request.getPart("file");

        String fileName = filePart.getSubmittedFileName();

        long fileSize = filePart.getSize();

        String fileType = filePart.getContentType();

        String uploadPath = getServletContext().getRealPath("") + File.separator + "uploads";

        File uploadDir = new File(uploadPath);

        if (!uploadDir.exists()) {
            uploadDir.mkdir();
        }

        filePart.write(uploadPath + File.separator + fileName);

        out.println("<h2>File Uploaded Successfully</h2>");

        out.println("<h3>File Name: " + fileName + "</h3>");

        out.println("<h3>File Size: " + fileSize + " bytes</h3>");

        out.println("<h3>File Type: " + fileType + "</h3>");

        out.println("<h3>Saved Location: " + uploadPath + "</h3>");
    }
}
