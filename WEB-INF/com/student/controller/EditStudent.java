package com.student.controller;

import com.student.dao.StudentDAO;
import com.student.model.Student;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

public class EditStudent extends HttpServlet {
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        StudentDAO dao = new StudentDAO();
        Student s = dao.getStudentById(id);
        request.setAttribute("student", s);
        RequestDispatcher rd = request.getRequestDispatcher("NewFile.jsp?id=" + id);
        rd.forward(request, response);
    }
    
}
