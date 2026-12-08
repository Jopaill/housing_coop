package com.jordanpaille.housing.coop.dao.admin;

import com.jordanpaille.housing.coop.entity.Admin;
import lombok.AllArgsConstructor;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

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

    @Override
    public List<Admin> getAllAdmins() {
        String sql = """
                SELECT admin_id, admin_name
                FROM admins
                ORDER BY admin_name
                """;

        return jdbc.query(sql, (rs, rowNum) -> new Admin(
                rs.getLong("admin_id"),
                rs.getString("admin_name")));
    }
}
