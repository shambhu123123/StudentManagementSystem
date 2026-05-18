<%@ page language="java"
contentType="text/html;charset=UTF-8"%>

<%@ page import="java.util.List"%>
<%@ page import="com.student.model.Student"%>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">

<title>Students List</title>

<link rel="stylesheet"
href="css/style.css">

<style>

table{

    width: 100%;
    border-collapse: collapse;
    margin-top: 20px;
}

table, th, td{

    border: 1px solid #ccc;
}

th, td{

    padding: 12px;
    text-align: center;
}

th{

    background: #3498db;
    color: white;
}

</style>

</head>

<body>

<div class="container"
style="width:900px;">

<h2>Students List</h2>

<table>

<tr>

    <th>ID</th>
    <th>Name</th>
    <th>Email</th>
    <th>Course</th>
    <th>Marks</th>

</tr>

<%

List<Student> students =
(List<Student>)
request.getAttribute("students");

for(Student s : students){

%>

<tr>

    <td><%= s.getId() %></td>

    <td><%= s.getName() %></td>

    <td><%= s.getEmail() %></td>

    <td><%= s.getCourse() %></td>

    <td><%= s.getMarks() %></td>

</tr>

<%
}
%>

</table>

<a href="addStudent.jsp">
Add More Students
</a>

</div>

</body>
</html>