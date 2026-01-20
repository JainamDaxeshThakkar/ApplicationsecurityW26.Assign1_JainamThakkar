<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Registration Form</title>

<style>
body {
    font-family: Arial, sans-serif;
}

.form-container {
    width: 450px;
    margin: 60px auto;
    border: 2px solid #000;
    padding: 20px;
}

h2 {
    text-align: center;
}

table {
    width: 100%;
}

td {
    padding: 6px;
}
</style>

<script>
function validate() {

    var uid = document.form.userid.value;
    var pass = document.form.password.value;
    var name = document.form.name.value;
    var country = document.form.country.value;
    var zip = document.form.zip.value;
    var email = document.form.email.value;

    if (uid.length < 5 || uid.length > 12) {
        alert("User id must be of length 5 to 12");
        return false;
    }

    if (pass.length < 7 || pass.length > 12) {
        alert("Password must be of length 7 to 12");
        return false;
    }

    if (!/^[A-Za-z]+$/.test(name)) {
        alert("Name must contain alphabets only");
        return false;
    }

    if (country == "Default") {
        alert("Please select a country");
        return false;
    }

    if (!/^[0-9]+$/.test(zip)) {
        alert("ZIP code must be numeric only");
        return false;
    }

    var emailPattern = /^[^ ]+@[^ ]+\.[a-z]{2,3}$/;
    if (!email.match(emailPattern)) {
        alert("Invalid email address");
        return false;
    }

    return true;
}
</script>
</head>

<body>
<h2>Registration Form</h2>

<form name="form" action="StudentServlet" method="post" onsubmit="return validate()">

User id:
<input type="text" name="userid"><br><br>

Password:
<input type="password" name="password"><br><br>

Name:
<input type="text" name="name"><br><br>

Address:
<input type="text" name="address"><br><br>

Country:
<select name="country">
    <option value="Default">Please select a country</option>
    <option>Canada</option> 
    <option>USA</option>
     <option>China</option>
    <option>Japan</option>
    <option>Brazil</option>
</select><br><br>

ZIP Code:
<input type="text" name="zip"><br><br>

Email:
<input type="text" name="email"><br><br>

Sex:
<input type="radio" name="sex" value="Male">Male
<input type="radio" name="sex" value="Female">Female<br><br>

Language:
<input type="checkbox" name="language" value="English">English
<input type="checkbox" name="language" value="Hindi">Hindi
<input type="checkbox" name="language" value="Arabic">Arabic<br><br>

About:
<textarea name="about"></textarea><br><br>

<input type="submit" value="Submit">

</form>
</body>
</html>
