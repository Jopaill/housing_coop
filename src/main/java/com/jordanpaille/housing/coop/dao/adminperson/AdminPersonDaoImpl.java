package com.jordanpaille.housing.coop.dao.adminperson;

import lombok.AllArgsConstructor;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

@AllArgsConstructor
@Repository
public class AdminPersonDaoImpl implements AdminPersonDao {

    private final NamedParameterJdbcTemplate jdbc;

    @Override
    public int createAdminPerson(long personId, long adminId) {
        String sql = """
                INSERT INTO admin_person
                    (person_id, admin_id)
                VALUES
                    (:person_id, :admin_id)
                """;
        MapSqlParameterSource params = parameters(personId, adminId);
        return jdbc.update(sql, params);
    }

    @Override
    public int deleteAdminPerson(long personId, long adminId) {
        String sql = """
                DELETE FROM admin_person
                WHERE
                    person_id = :person_id
                    AND admin_id = :admin_id
                """;
        MapSqlParameterSource params = parameters(personId, adminId);
        return jdbc.update(sql, params);
    }

    private MapSqlParameterSource parameters(long personId, long adminId) {
        return new MapSqlParameterSource()
                .addValue("person_id", personId)
                .addValue("admin_id", adminId);
    }
}
