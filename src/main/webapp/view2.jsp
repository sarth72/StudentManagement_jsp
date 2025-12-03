<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="java.util.List,sarth.Student" %>
   
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<style>

body {
    align-items: center;
    justify-content: center;
}
.head{
background:linear-gradient(to right,grey,beige);
justify-content: center;
border-radius: 5px;
box-shadow: 0 5px 10px black;
padding:30px;
margin: 200px;}
h1{
text-align: center;
color: dark blue;
}

h3{
text-align: center;
color: green;
}

</style>


<% 
  Student s=(Student)request.getAttribute("stu");
/*String id=(String)request.getAttribute("s");
   String name=(String)request.getAttribute("n");
   String email=(String)request.getAttribute("e");
   String gen=(String)request.getAttribute("g");
   String course=(String)request.getAttribute("c");*/
%>
<div class="head">
<h1>Student registeration</h1>
<h3> you resteration id is :<%=s.getSid() %></h3>
<h3> thank you <%=s.getName() %> for choosing this course !!!</h3>
<h3><%=s.getEmail() %></h3>
<h3>i am ===<%=s.getGen() %></h3>
<h3><%=s.getCourse() %></h3>
</div>
</body>
</html>