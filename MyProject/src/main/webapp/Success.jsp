<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<br>

<br>
<h1>Welcome <%= request.getParameter("loginName") %></h1>
<br>
<hr>
<h2>Enter Student Details </h2>
<hr>

<form action="AddStudent" method="post">

Enter id<input type="text" name="id"/>
<br>
<br>
Enter Name<input type="text" name="name"/>
<br>
<br>
Enter City <input type="text" name="city"/>
<br>
<br>
Enter Email <input type="email" name="email"/>
<br>
<br>
<input type="submit" value="Update Data" />

</form>

</body>
</html>