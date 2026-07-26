package com.codegnan.app.javawebapp10.service;

import com.codegnan.app.javawebapp10.dao.UserDao;
import com.codegnan.app.javawebapp10.dao.UserDaoImpl;
import com.codegnan.app.javawebapp10.dto.CredentialsDto;
import com.codegnan.app.javawebapp10.dto.UserDto;
import com.codegnan.app.javawebapp10.entity.Credentials;
import com.codegnan.app.javawebapp10.entity.User;

import java.util.ArrayList;
import java.util.List;

public class UserServiceImpl implements UserService {
    UserDao userDao = new UserDaoImpl();

    @Override
    public boolean signUp(UserDto userDto, CredentialsDto credentialsDto) {
        return userDao.save(userDto, credentialsDto);
    }

    @Override
    public boolean signIn(CredentialsDto credentialsDto) {

        Credentials credentials = new Credentials(
                credentialsDto.getUsername(),
                credentialsDto.getLoginPassword()
        );

        return userDao.signIn(credentials);
    }
    @Override
    public boolean updatePassword(CredentialsDto credentialsDto) {

        Credentials credentials =
                new Credentials(
                        credentialsDto.getUsername(),
                        credentialsDto.getLoginPassword()
                );

        return userDao.updatePassword(credentials);

    }
    @Override
    public boolean deleteUser(UserDto userDto) {

        return userDao.deleteUser(userDto.getUserId());

    }
    @Override
    public List<UserDto> viewAllUsers() {

        List<User> users = userDao.viewAllUsers();

        List<UserDto> userDtos = new ArrayList<>();

        for (User user : users) {

            UserDto userDto = new UserDto();
            CredentialsDto credentialsDto = new CredentialsDto();

            userDto.setUserId(user.getUserId());
            userDto.setFirstName(user.getFirstName());
            userDto.setLastName(user.getLastName());

            Credentials credentials = user.getCredentials();

            if (credentials != null) {
                credentialsDto.setUsername(credentials.getUsername());
                credentialsDto.setLoginPassword(credentials.getLoginPassword());

                userDto.setCredentialsDto(credentialsDto);
            }

            userDtos.add(userDto);
        }

        return userDtos;
    }
}