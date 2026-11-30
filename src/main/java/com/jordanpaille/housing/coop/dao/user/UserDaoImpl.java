package com.jordanpaille.housing.coop.dao.user;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

@AllArgsConstructor
@Slf4j
@Repository
public class UserDaoImpl implements UserDao {

    private final NamedParameterJdbcTemplate jdbc;

    @Override
    public int createUser(String username) {
        String sql = """
                INSERT INTO users
                    (username, password, enabled)
                VALUES
                   (:username,    '123', FALSE)
                """;
        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("username", username);
        return jdbc.update(sql, params);
    }

    @Override
    public int deleteUser(String username) {
        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("username", username);

        jdbc.update("""
                DELETE FROM person_apartment
                WHERE person_id IN (SELECT person_id FROM persons WHERE username = :username)
                """, params);
        jdbc.update("""
                DELETE FROM admin_person
                WHERE person_id IN (SELECT person_id FROM persons WHERE username = :username)
                """, params);
        jdbc.update("""
                DELETE FROM person_committee
                WHERE person_id IN (SELECT person_id FROM persons WHERE username = :username)
                """, params);
        jdbc.update("""
                DELETE FROM person_responsibility
                WHERE person_id IN (SELECT person_id FROM persons WHERE username = :username)
                """, params);
        jdbc.update("DELETE FROM persons WHERE username = :username", params);
        jdbc.update("DELETE FROM password_reset_tokens WHERE username = :username", params);
        jdbc.update("DELETE FROM authorities WHERE username = :username", params);
        return jdbc.update("DELETE FROM users WHERE username = :username", params);
    }

    @Override
    public int modifyUsername(String previousUsername, String newUsername) {
        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("previous_username", previousUsername)
                .addValue("new_username", newUsername);

        jdbc.update("""
                INSERT INTO users (username, password, enabled)
                SELECT :new_username, password, enabled
                FROM users
                WHERE username = :previous_username
                """, params);
        jdbc.update("UPDATE persons SET username = :new_username WHERE username = :previous_username", params);
        jdbc.update("UPDATE authorities SET username = :new_username WHERE username = :previous_username", params);
        jdbc.update("UPDATE password_reset_tokens SET username = :new_username WHERE username = :previous_username", params);
        return jdbc.update("DELETE FROM users WHERE username = :previous_username", params);
    }
}
