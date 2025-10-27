package com.example;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/submitProfile")
public class StudentServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        req.setAttribute("name", req.getParameter("name"));
        req.setAttribute("roll", req.getParameter("roll"));
        req.setAttribute("course", req.getParameter("course"));
        req.setAttribute("email", req.getParameter("email"));
        req.getRequestDispatcher("result.jsp").forward(req, res);
    }
}

