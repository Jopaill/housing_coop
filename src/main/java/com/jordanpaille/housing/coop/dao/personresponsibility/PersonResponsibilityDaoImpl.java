package com.jordanpaille.housing.coop.dao.personresponsibility;

import lombok.AllArgsConstructor;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

@AllArgsConstructor
@Repository
public class PersonResponsibilityDaoImpl implements PersonResponsibilityDao {

    private final NamedParameterJdbcTemplate jdbc;

    @Override
    public int createPersonResponsibility(long personId, long responsibilityId) {
        String sql = """
                INSERT INTO person_responsibility (person_id, responsibility_id)
                VALUES (:person_id, :responsibility_id)
                """;
        MapSqlParameterSource params = parameters(personId, responsibilityId);
        return jdbc.update(sql, params);
    }

    @Override
    public int deletePersonResponsibility(long personId, long responsibilityId) {
        String sql = """
                DELETE FROM person_responsibility
                WHERE person_id = :person_id
                  AND responsibility_id = :responsibility_id
                """;
        MapSqlParameterSource params = parameters(personId, responsibilityId);
        return jdbc.update(sql, params);
    }

    private MapSqlParameterSource parameters(long personId, long responsibilityId) {
        return new MapSqlParameterSource()
                .addValue("person_id", personId)
                .addValue("responsibility_id", responsibilityId);
    }
}
