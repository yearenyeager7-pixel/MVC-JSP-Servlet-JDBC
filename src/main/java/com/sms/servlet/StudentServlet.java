package com.sms.servlet;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import com.sms.dao.StudentDAO;
import com.sms.model.Student;

public class StudentServlet extends HttpServlet {
    private StudentDAO dao = new StudentDAO();

    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        String action = req.getParameter("action");

        try {
            if ("delete".equals(action)) {
                int id = Integer.parseInt(req.getParameter("id"));
                dao.deleteStudent(id);
                res.sendRedirect("principal-dashboard.jsp");
            } else {
                res.sendRedirect("principal-dashboard.jsp");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        String action = req.getParameter("action");

        try {
            if ("add".equals(action)) {
                String name = req.getParameter("name");
                String email = req.getParameter("email");
                String course = req.getParameter("course");
                String pass = req.getParameter("password");
                Student s = new Student(name, email, course, pass);
                dao.addStudent(s);
                res.sendRedirect("principal-dashboard.jsp");
            } else if ("update".equals(action)) {
                int id = Integer.parseInt(req.getParameter("id"));
                String name = req.getParameter("name");
                String course = req.getParameter("course");
                String email = req.getParameter("email");
                String pass = req.getParameter("password");
                Student s = new Student(id, name, email, course, pass);
                dao.updateStudent(s);
                res.sendRedirect("principal-dashboard.jsp");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
