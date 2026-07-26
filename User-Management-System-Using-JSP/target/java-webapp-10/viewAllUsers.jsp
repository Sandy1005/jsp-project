<%@ page import="java.util.List"%>
<%@ page import="com.codegnan.app.javawebapp10.dto.UserDto"%>
<%@ page import="com.codegnan.app.javawebapp10.service.UserService"%>
<%@ page import="com.codegnan.app.javawebapp10.service.UserServiceImpl"%>

<%
UserService userService = new UserServiceImpl();

List<UserDto> users = userService.viewAllUsers();
%>

<!DOCTYPE html>
<html>
<head>
    <title>View All Users</title>
</head>
<body>

<h2>All Users</h2>

<table border="1">

<tr>
    <th>User ID</th>
    <th>First Name</th>
    <th>Last Name</th>
    <th>Username</th>
    <th>Password</th>
</tr>

<%
for(UserDto user : users){
%>

<tr>
    <td><%= user.getUserId() %></td>
    <td><%= user.getFirstName() %></td>
    <td><%= user.getLastName() %></td>
    <td><%= user.getCredentialsDto().getUsername() %></td>
    <td><%= user.getCredentialsDto().getLoginPassword() %></td>
</tr>

<%
}
%>

</table>

</body>
</html>