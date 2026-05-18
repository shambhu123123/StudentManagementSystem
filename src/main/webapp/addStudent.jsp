<%@ page language="java"
contentType="text/html;charset=UTF-8"%>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">

<title>Add Student</title>

<link rel="stylesheet"
href="css/style.css">

</head>

<body>

<div class="container">

<h2>Add Student</h2>

<form action="addStudent"
method="post">

    <label>Name</label>

    <input type="text"
           name="name"
           required>

    <label>Email</label>

    <input type="email"
           name="email"
           required>

    <label>Course</label>

    <input type="text"
           name="course"
           required>

    <label>Marks</label>

    <input type="number"
           step="0.01"
           name="marks"
           required>

    <button type="submit">
        Add Student
    </button>

</form>

<a href="index.jsp">
Back to Home
</a>

</div>

</body>
</html>