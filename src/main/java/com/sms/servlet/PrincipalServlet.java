package com.sms.servlet;

import com.sms.dao.PrincipalDAO;
import com.sms.model.Principal;
import com.sms.util.DBUtil;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;

public class PrincipalServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        String username = req.getParameter("email");
        String password = req.getParameter("password");

        PrincipalDAO dao = new PrincipalDAO();
        Principal principal = dao.validatePrincipal(username, password);

        if (principal != null) {
            HttpSession session = req.getSession();
            session.setAttribute("principal", principal);
            res.sendRedirect("principal-dashboard.jsp");
        } else {
            res.sendRedirect("index.jsp?error=Invalid Principal Credentials");
        }
    }
}
