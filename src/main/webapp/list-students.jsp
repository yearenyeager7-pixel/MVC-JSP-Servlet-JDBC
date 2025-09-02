<%@ page import="java.util.*, com.sms.dao.StudentDAO, com.sms.model.Student" %>
<%
    String principal = (String) session.getAttribute("principal");
    if (principal == null) {
        response.sendRedirect("index.jsp?error=Please login");
        return;
    }

    StudentDAO dao = new StudentDAO();
    List<Student> students = dao.getAllStudents();
%>
<html>
<head><title>Student List</title></head>
<body>
<h2>All Students</h2>
<a href="add-student.jsp">Add Student</a><br><br>
<table border="1" cellpadding="10">
<tr>
  <th>ID</th>
  <th>Name</th>
  <th>Email</th>
  <th>Course</th>
  <th>Actions</th>
</tr>
<% for(Student s : students) { %>
<tr>
  <td><%= s.getId() %></td>
  <td><%= s.getName() %></td>
  <td><%= s.getEmail() %></td>
  <td><%= s.getCourse() %></td>
  <td>
    <a href="edit-student.jsp?id=<%= s.getId() %>">Edit</a> |
    <a href="StudentServlet?action=delete&id=<%= s.getId() %>">Delete</a>
  </td>
</tr>
<% } %>
</table>
</body>
</html>
