package com.codegnan.app.javawebapp10.service;

import com.codegnan.app.javawebapp10.dto.CredentialsDto;
import com.codegnan.app.javawebapp10.dto.UserDto;
import java.util.List;


public interface UserService {
    boolean signUp(UserDto userDto, CredentialsDto credentialsDto);
    boolean updatePassword(CredentialsDto credentialsDto);
    boolean signIn(CredentialsDto credentialsDto);
    boolean deleteUser(UserDto userDto);
    List<UserDto> viewAllUsers();
}