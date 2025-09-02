<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body bgcolor = "pink">

	<div style="text-align: center">
	<h1> JSP DEMO</h1>
	<%! String name, designation; int id,age,salary;%>
	<%
            id = Integer.parseInt(request.getParameter("id"));
            name = request.getParameter("name");
            age = Integer.parseInt(request.getParameter("age"));
            salary = Integer.parseInt(request.getParameter("salary"));
            designation = request.getParameter("desig");
     %>
   	<h2>Employee Details</h2>
        <p>ID: <%= id %></p>
        <p>Name: <%= name %></p>
        <p>Age: <%= age %></p>
        <p>Salary: <%= salary %></p>
        <p>Designation: <%= designation %></p>
	</div>
	
</body>
</html> 