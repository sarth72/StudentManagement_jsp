
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="sarth.Student" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Search Result</title>
<style>
body {
    align-items: center;
    justify-content: center;
}
table { margin: auto; border-collapse: collapse; width: 50%; box-shadow: 0 8px 10px black; }

th, td { border: 1px solid #333; padding: 8px; text-align: center; }

th { background: radial-gradient(circle,beige,grey);}
h1 { text-align: center; color: darkblue; }
</style>
</head>
<body>
<h1>Student Details</h1>
<%
    Student s = (Student) request.getAttribute("stu");
    if (s != null) {
%>
<table>
<tr><th>ID</th><th>Name</th><th>Email</th><th>Course</th><th>Gender</th></tr>
<tr>
    <td><%= s.getSid() %></td>
    <td><%= s.getName() %></td>
    <td><%= s.getEmail() %></td>
    <td><%= s.getCourse() %></td>
    <td><%= s.getGen() %></td>
</tr>
</table>
<%
    } else {
%>
<h3 style="text-align:center; color:red;">No student found!</h3>
<%
    }
%>
</body>
</html>
