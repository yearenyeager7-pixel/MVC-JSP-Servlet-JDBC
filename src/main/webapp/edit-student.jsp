<%@ page import="com.sms.dao.StudentDAO, com.sms.model.Student" %>
<%
    int id = Integer.parseInt(request.getParameter("id"));
    StudentDAO dao = new StudentDAO();
    Student s = dao.getAllStudents().stream().filter(st -> st.getId() == id).findFirst().orElse(null);
%>
<html>
<head><title>Edit Student</title></head>
<body>
<h2>Edit Student</h2>
<form action="StudentServlet" method="post">
    <input type="hidden" name="action" value="update"/>
    <input type="hidden" name="id" value="<%= s.getId() %>"/>
    Name: <input type="text" name="name" value="<%= s.getName() %>"/><br><br>
    Email: <input type="text" name="email" value="<%= s.getEmail() %>" readonly/><br><br>
    Course: <input type="text" name="course" value="<%= s.getCourse() %>"/><br><br>
    Password: <input type="text" name="password" value="<%= s.getPassword() %>"/><br><br>
    <input type="submit" value="Update"/>
</form>
</body>
</html>
