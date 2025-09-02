package com.sms.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.sms.dao.StudentDAO;
import com.sms.model.Student;
import com.sms.util.DBUtil;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        String role = req.getParameter("role");
        String email = req.getParameter("email");
        String pass = req.getParameter("password");

        HttpSession session = req.getSession();

        try {
            if(role.equals("student")) {
                StudentDAO dao = new StudentDAO();
                Student student = dao.getStudentByEmail(email);
                if(student != null && student.getPassword().equals(pass)) {
                    session.setAttribute("student", student);
                    res.sendRedirect("student-dashboard.jsp");
                } else {
                    res.sendRedirect("index.jsp?error=Invalid Student Login");
                }
            } else if(role.equals("principal")) {
                Connection con = DBUtil.getConnection();
                PreparedStatement ps = con.prepareStatement("SELECT * FROM Principal WHERE username=? AND password=?");
                ps.setString(1, email);
                ps.setString(2, pass);
                ResultSet rs = ps.executeQuery();
                if(rs.next()) {
                    session.setAttribute("principal", email);
                    System.out.println("Redirecting to principal-dashboard.jsp");
                    res.sendRedirect("principal-dashboard.jsp");
                } else {
                    res.sendRedirect("index.jsp?error=Invalid Principal Login");
                }
            } else {
                res.sendRedirect("index.jsp?error=Invalid role selected");
            }
        } catch(Exception e) {
            e.printStackTrace();
            res.sendRedirect("index.jsp?error=Something went wrong");
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.sendRedirect("index.jsp");
    }
}
