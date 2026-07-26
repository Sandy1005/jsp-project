<%@ page import="com.codegnan.app.javawebapp10.dto.CredentialsDto"%>
<%@ page import="com.codegnan.app.javawebapp10.service.UserService"%>
<%@ page import="com.codegnan.app.javawebapp10.service.UserServiceImpl"%>

<%
String username = request.getParameter("username");
String password = request.getParameter("newPassword");

if(username != null && password != null){

    CredentialsDto credentialsDto = new CredentialsDto();

    credentialsDto.setUsername(username);
    credentialsDto.setLoginPassword(password);

    UserService userService = new UserServiceImpl();

    boolean status = userService.updatePassword(credentialsDto);

    if(status){
%>

<h2>Password Updated Successfully</h2>

<%
    }else{
%>

<h2>Username Not Found</h2>

<a href="forgotPasswordForm.html">Try Again<a/>

<%
    }
}
%>