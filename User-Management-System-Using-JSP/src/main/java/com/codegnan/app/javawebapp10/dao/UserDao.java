package com.codegnan.app.javawebapp10.dao;

import com.codegnan.app.javawebapp10.dto.CredentialsDto;
import com.codegnan.app.javawebapp10.dto.UserDto;
import com.codegnan.app.javawebapp10.entity.Credentials;
import java.util.List;
import com.codegnan.app.javawebapp10.entity.User;

public interface UserDao {
    boolean save(UserDto userDto, CredentialsDto credentialsDto);
    boolean signIn(Credentials credentials);
    boolean updatePassword(Credentials credentials);
    boolean deleteUser(int userId);
    List<User> viewAllUsers();
}