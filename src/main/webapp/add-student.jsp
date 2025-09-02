<%@ page language="java" %>
<html>
<head><title>Add Student</title></head>
<body>
<h2>Add Student</h2>
<form action="StudentServlet" method="post">
    <input type="hidden" name="action" value="add"/>
    Name: <input type="text" name="name"/><br><br>
    Email: <input type="text" name="email"/><br><br>
    Course: <input type="text" name="course"/><br><br>
    Password: <input type="password" name="password"/><br><br>
    <input type="submit" value="Save"/>
</form>
</body>
</html>
