<html>
<head><title>Login</title></head>
<body>
<h2>Login</h2>
<form action="LoginServlet" method="post">
    Role: 
    <select name="role">
        <option value="student">Student</option>
        <option value="principal">Principal</option>
    </select><br><br>
    Username/Email: <input type="text" name="email"><br><br>
    Password: <input type="password" name="password"><br><br>
    <input type="submit" value="Login">
</form>
<font color="red">${param.error}</font>
</body>
</html>
