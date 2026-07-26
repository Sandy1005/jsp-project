<%@ page import="com.codegnan.app.javawebapp10.dto.UserDto"%>
<%@ page import="com.codegnan.app.javawebapp10.service.UserService"%>
<%@ page import="com.codegnan.app.javawebapp10.service.UserServiceImpl"%>

<%
int userId = Integer.parseInt(request.getParameter("userId"));

UserDto userDto = new UserDto();
userDto.setUserId(userId);

UserService userService = new UserServiceImpl();

boolean status = userService.deleteUser(userDto);

if(status){
%>

<h2>User Deleted Successfully</h2>

<%
}else{
%>

<h2>User Not Found</h2><br/>

<a href="deleteUserForm.html">Try Again<a/>

<%
}
%>