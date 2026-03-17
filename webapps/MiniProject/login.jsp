<%
String user = request.getParameter("user");
String pass = request.getParameter("pass");
String role = request.getParameter("role");

boolean valid = false;


if(role.equals("student") && user.equals("student") && pass.equals("123"))
{
valid = true;
}
else if(role.equals("admin") && user.equals("admin") && pass.equals("admin123"))
{
valid = true;
}
%>

<html>

<head>
<link rel="stylesheet" href="style.css">
</head>

<body>

<div class="box">

<%
if(valid)
{

if(role.equals("student"))
{
%>

<h2>Student Dashboard</h2>

<p>Welcome <%= user %></p>

<ul>
<li>View Profile</li>
<li>Check Marks</li>
<li>View Attendance</li>
</ul>

<%
}
else if(role.equals("admin"))
{
%>

<h2>Admin Dashboard</h2>

<p>Welcome <%= user %></p>

<ul>
<li>Add Student</li>
<li>Manage Results</li>
<li>View Reports</li>
</ul>

<%
}

}
else
{
%>

<h2>Invalid Login</h2>
<p>Wrong username or password</p>

<a href="login.html">Try Again</a>

<%
}
%>

<br>
<a href="login.html">Logout</a>

</div>

</body>
</html>