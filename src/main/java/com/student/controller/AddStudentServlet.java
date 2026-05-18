package com.student.controller;

import java.io.IOException;

import com.student.dao.StudentDAO;
import com.student.model.Student;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/addStudent")
public class AddStudentServlet
        extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String name =
                request.getParameter("name");

        String email =
                request.getParameter("email");

        String course =
                request.getParameter("course");

        double marks =
                Double.parseDouble(
                        request.getParameter("marks"));

        Student student =
                new Student(name,
                            email,
                            course,
                            marks);

        StudentDAO dao =
                new StudentDAO();

        dao.addStudent(student);

        response.sendRedirect("viewStudents");
    }
}