
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List,sarth.Student" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>All Students</title>
<style>
body{
background-image:url("a.jpg");}
table {
    width: 80%;
    margin: auto;
    border-collapse: collapse;
    box-shadow: 0 8px 10px grey;
}
th, td {
    border: 1px solid #333;
    padding: 8px;
    text-align: center;
}
th { background: radial-gradient(circle,beige,grey);}
h1 {
    text-align: center;
    color: darkblue;
}

</style>
</head>
<body>
<h1>All Students</h1>
<%
    List<Student> s1 = (List<Student>) request.getAttribute("students");
    if (s1 != null && !s1.isEmpty()) {
%>
<table>
<thead>
<tr>
    <th>ID</th>
    <th>Name</th>
    <th>Email</th>
    <th>Course</th>
    <th>Gender</th>
</tr></thead>
<%
    for (Student s : s1) {
%>
<tr>
    <td><%= s.getSid() %></td>
    <td><%= s.getName() %></td>
    <td><%= s.getEmail() %></td>
    <td><%= s.getCourse() %></td>
    <td><%= s.getGen() %></td>
</tr>
<%
    }
%>
</table>
<%
    } else {
%>
<h3 style="text-align:center; color:red;">No students found!</h3>
<%
    }
%>
</body>
</html>