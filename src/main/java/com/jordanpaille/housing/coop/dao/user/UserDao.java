package com.jordanpaille.housing.coop.dao.user;

public interface UserDao {
    int createUser(String username);

    int deleteUser(String username);

    int modifyUsername(String previousUsername, String newUsername);
}
