<%@ page import="com.codegnan.app.javawebapp10.dto.CredentialsDto"%>
<%@ page import="com.codegnan.app.javawebapp10.service.UserService"%>
<%@ page import="com.codegnan.app.javawebapp10.service.UserServiceImpl"%>

<%
String username = request.getParameter("username");
String password = request.getParameter("password");

CredentialsDto credentialsDto = new CredentialsDto();
credentialsDto.setUsername(username);
credentialsDto.setLoginPassword(password);

UserService userService = new UserServiceImpl();

boolean status = userService.signIn(credentialsDto);

if(status){
%>

<h2>Sign In Successful</h2>

<%
}else{
%>

<h2>Invalid Username or Password</h2><br/>

<a href="signInForm.html">Try Again</a>


<%
}
%>