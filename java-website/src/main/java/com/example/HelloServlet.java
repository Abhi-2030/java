package com.example;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/hello")
public class HelloServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        response.getWriter().println("""
            <!DOCTYPE html>
            <html>
            <head><title>Java 21 Website</title></head>
            <body>
                <h1>Hello All!</h1>
                <h2>Java 21 Website</h2>
                <p>This website is built using Maven.</p>
            </body>
            </html>
            """);
    }
}
