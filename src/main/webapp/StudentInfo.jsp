<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Student Info</title>
<style>
body {
    font-family: Arial, sans-serif;
}

.info-container {
    width: 400px;
    margin: 60px auto;
    border: 2px solid #000;
    padding: 20px;
}

h2 {
    text-align: center;
}
</style>
</head>
<body>

<h2>Registration Successful</h2>

<p>User ID: ${student.userid}</p>
<p>Name: ${student.name}</p>
<p>Email: ${student.email}</p>
<p>Country: ${student.country}</p>

</body>
</html>
