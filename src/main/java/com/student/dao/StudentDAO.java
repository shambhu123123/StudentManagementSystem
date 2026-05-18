package com.student.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import java.util.ArrayList;
import java.util.List;

import com.student.db.DBConnection;
import com.student.model.Student;

public class StudentDAO {

    Connection con = null;
    PreparedStatement ps = null;

    // ADD STUDENT

    public void addStudent(Student student) {

        try {

            con = DBConnection.getConnection();

            String query =
            "insert into students(name,email,course,marks) values(?,?,?,?)";

            ps = con.prepareStatement(query);

            ps.setString(1, student.getName());
            ps.setString(2, student.getEmail());
            ps.setString(3, student.getCourse());
            ps.setDouble(4, student.getMarks());

            int rows = ps.executeUpdate();

            if(rows > 0) {

                System.out.println("Student Added");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // VIEW ALL STUDENTS

    public List<Student> getAllStudents() {

        List<Student> list = new ArrayList<>();

        try {

            con = DBConnection.getConnection();

            String query =
                    "select * from students";

            ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            while(rs.next()) {

                Student student = new Student();

                student.setId(rs.getInt("id"));
                student.setName(rs.getString("name"));
                student.setEmail(rs.getString("email"));
                student.setCourse(rs.getString("course"));
                student.setMarks(rs.getDouble("marks"));

                list.add(student);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return list;
    }
}