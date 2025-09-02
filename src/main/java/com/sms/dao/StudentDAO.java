package com.sms.dao;
import java.sql.*;
import java.util.*;
import com.sms.model.Student;
import com.sms.util.DBUtil;

public class StudentDAO {
    
    public List<Student> getAllStudents() throws Exception {
        Connection con = DBUtil.getConnection();
        PreparedStatement ps = con.prepareStatement("SELECT * FROM students");
        ResultSet rs = ps.executeQuery();
        List<Student> list = new ArrayList<>();
        while(rs.next()) {
            list.add(new Student(rs.getInt("id"), rs.getString("name"),
                    rs.getString("email"), rs.getString("course"), rs.getString("password")));
        }
        return list;
    }

    public Student getStudentByEmail(String email) throws Exception {
        Connection con = DBUtil.getConnection();
        PreparedStatement ps = con.prepareStatement("SELECT * FROM students WHERE email=?");
        ps.setString(1, email);
        ResultSet rs = ps.executeQuery();
        if(rs.next()) {
            return new Student(rs.getInt("id"), rs.getString("name"),
                    rs.getString("email"), rs.getString("course"), rs.getString("password"));
        }
        return null;
    }

    public void addStudent(Student s) throws Exception {
        Connection con = DBUtil.getConnection();
        PreparedStatement ps = con.prepareStatement(
            "INSERT INTO students(name, email, course, password) VALUES (?, ?, ?, ?)");
        ps.setString(1, s.getName());
        ps.setString(2, s.getEmail());
        ps.setString(3, s.getCourse());
        ps.setString(4, s.getPassword());
        ps.executeUpdate();
    }

    public void updateStudent(Student s) throws Exception {
        Connection con = DBUtil.getConnection();
        PreparedStatement ps = con.prepareStatement(
            "UPDATE students SET name=?, course=? WHERE id=?");
        ps.setString(1, s.getName());
        ps.setString(2, s.getCourse());
        ps.setInt(3, s.getId());
        ps.executeUpdate();
    }

    public void deleteStudent(int id) throws Exception {
        Connection con = DBUtil.getConnection();
        PreparedStatement ps = con.prepareStatement("DELETE FROM students WHERE id=?");
        ps.setInt(1, id);
        ps.executeUpdate();
    }
}
