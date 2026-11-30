package com.jordanpaille.housing.coop.dao.authority;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;


@AllArgsConstructor
@Slf4j
@Repository
public class AuthorityDaoImpl implements AuthorityDao {

    private final NamedParameterJdbcTemplate jdbc;

    @Override
    public int createUsernameAuthority(String username, String authority) {
        String sql = """
                INSERT INTO authorities
                    (username, authority)
                VALUES
                   (:username, :authority)
                """;
        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("username", username)
                .addValue("authority", authority);
        return jdbc.update(sql, params);
    }
}
