package com.jordanpaille.housing.coop.dao.responsibility;

import lombok.AllArgsConstructor;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

@AllArgsConstructor
@Repository
public class ResponsibilityDaoImpl implements ResponsibilityDao {

    private final NamedParameterJdbcTemplate jdbc;

    @Override
    public int createResponsibility(String responsibilityName, String committeeName) {
        String sql = """
                INSERT INTO responsibilities
                    (responsibility_name, committee_id)
                SELECT
                    :responsibility_name,
                    committee_id
                FROM committees
                WHERE committee_name = :committee_name
                """;
        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("responsibility_name", responsibilityName)
                .addValue("committee_name", committeeName);
        return jdbc.update(sql, params);
    }
}
