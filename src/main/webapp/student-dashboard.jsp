<%@ page import="com.sms.model.Student" %>
<%
    Student student = (Student) session.getAttribute("student");
    if(student == null) {
        response.sendRedirect("index.jsp?error=Please login");
        return;
    }
%>
<h2>Welcome, <%= student.getName() %></h2>
<p>Email: <%= student.getEmail() %></p>
<p>Course: <%= student.getCourse() %></p>
