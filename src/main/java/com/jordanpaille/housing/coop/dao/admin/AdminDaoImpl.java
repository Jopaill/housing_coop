package com.jordanpaille.housing.coop.dao.admin;

import lombok.AllArgsConstructor;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

@AllArgsConstructor
@Repository
public class AdminDaoImpl implements AdminDao {

    private final NamedParameterJdbcTemplate jdbc;

    @Override
    public int createAdmin(String adminName) {
        String sql = """
                INSERT INTO admins (admin_name)
                VALUES (:admin_name)
                """;
        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("admin_name", adminName);
        return jdbc.update(sql, params);
    }
}
