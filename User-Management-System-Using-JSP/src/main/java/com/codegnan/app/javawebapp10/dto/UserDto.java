package com.codegnan.app.javawebapp10.dto;

public class UserDto {

    private int userId;
    private String firstName;
    private String lastName;
    private CredentialsDto credentialsDto;

    public UserDto() {
    }

    public UserDto(int userId, String firstName, String lastName, CredentialsDto credentialsDto) {
        this.userId = userId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.credentialsDto = credentialsDto;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public CredentialsDto getCredentialsDto() {
        return credentialsDto;
    }

    public void setCredentialsDto(CredentialsDto credentialsDto) {
        this.credentialsDto = credentialsDto;
    }

    @Override
    public String toString() {
        return "UserDto{" +
                "userId=" + userId +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", credentialsDto=" + credentialsDto +
                '}';
    }
}