package com.codegnan.app.javawebapp10.dao;

import com.codegnan.app.javawebapp10.dto.CredentialsDto;
import com.codegnan.app.javawebapp10.dto.UserDto;
import com.codegnan.app.javawebapp10.entity.Credentials;
import com.codegnan.app.javawebapp10.entity.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class UserDaoImpl implements UserDao {
    @Override
    public boolean save(UserDto userDto, CredentialsDto credentialsDto) {
        boolean isUserSaved = false;

        User user = new User(userDto.getFirstName(), userDto.getLastName());
        Credentials credentials = new Credentials(credentialsDto.getUsername(), credentialsDto.getLoginPassword());

        String sqlQuery1 = "INSERT INTO credentials(username, login_password) VALUES (?,?);";
        String sqlQuery2 = "INSERT INTO users (first_name, last_name, credentials_id) VALUES (?,?,?);";

        try (Connection connection = DatabaseUtility.getDatabaseConnection();
             PreparedStatement preparedStatement1 = connection.prepareStatement(sqlQuery1, Statement.RETURN_GENERATED_KEYS);
             PreparedStatement preparedStatement2 = connection.prepareStatement(sqlQuery2)) {

            connection.setAutoCommit(false);

            preparedStatement1.setString(1, credentials.getUsername());
            preparedStatement1.setString(2, credentials.getLoginPassword());
            int numOfRows = preparedStatement1.executeUpdate();
            if (numOfRows != 0) {
                ResultSet resultSet = preparedStatement1.getGeneratedKeys();
                resultSet.next();
                int credentials_id = resultSet.getInt(1);

                preparedStatement2.setString(1, user.getFirstName());
                preparedStatement2.setString(2, user.getLastName());
                preparedStatement2.setInt(3, credentials_id);
                numOfRows = preparedStatement2.executeUpdate();
                if (numOfRows != 0) {
                    connection.commit();

                    isUserSaved = true;
                }
            }
        } catch (SQLException sqlEx) {
            sqlEx.printStackTrace();
        }

        return isUserSaved;
    }

    @Override
    public boolean signIn(Credentials credentials) {

        Connection connection = DatabaseUtility.getDatabaseConnection();

        String query =
                "SELECT * FROM credentials WHERE username=? AND login_password=?";

        try {

            PreparedStatement preparedStatement =
                    connection.prepareStatement(query);

            preparedStatement.setString(1, credentials.getUsername());
            preparedStatement.setString(2, credentials.getLoginPassword());

            ResultSet resultSet = preparedStatement.executeQuery();

            return resultSet.next();

        } catch (SQLException sqlEx) {
            sqlEx.printStackTrace();
        }

        return false;
    }
    @Override
    public boolean updatePassword(Credentials credentials) {

        Connection connection =
                DatabaseUtility.getDatabaseConnection();

        String query =
                "update credentials set login_password=? where username=?";

        try {

            PreparedStatement preparedStatement =
                    connection.prepareStatement(query);

            preparedStatement.setString(
                    1,
                    credentials.getLoginPassword());

            preparedStatement.setString(
                    2,
                    credentials.getUsername());

            int result =
                    preparedStatement.executeUpdate();

            return result > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;

    }
    @Override
    public boolean deleteUser(int userId) {

        Connection connection = DatabaseUtility.getDatabaseConnection();

        String query = "DELETE FROM users WHERE user_id = ?";

        try {

            PreparedStatement preparedStatement =
                    connection.prepareStatement(query);

            preparedStatement.setInt(1, userId);

            int result = preparedStatement.executeUpdate();

            return result > 0;

        } catch (SQLException sqlEx) {
            sqlEx.printStackTrace();
        }

        return false;
    }
    @Override
    public List<User> viewAllUsers() {

        List<User> users = new ArrayList<>();

        Connection connection = DatabaseUtility.getDatabaseConnection();

        String query = "SELECT u.user_id, u.first_name, u.last_name, c.username, c.login_password " +
                "FROM users u INNER JOIN credentials c " +
                "ON u.credentials_id = c.credentials_id";
        try {

            PreparedStatement preparedStatement =
                    connection.prepareStatement(query);

            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {

                User user = new User();

                user.setUserId(resultSet.getInt("user_id"));
                user.setFirstName(resultSet.getString("first_name"));
                user.setLastName(resultSet.getString("last_name"));

                Credentials credentials = new Credentials();

                credentials.setUsername(resultSet.getString("username"));
                credentials.setLoginPassword(resultSet.getString("login_password"));

                user.setCredentials(credentials);

                users.add(user);
            }

        } catch (SQLException sqlEx) {
            sqlEx.printStackTrace();
        }

        return users;
    }
}