package com.jordanpaille.housing.coop.dao.personcommittee;

import lombok.AllArgsConstructor;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

@AllArgsConstructor
@Repository
public class PersonCommitteeDaoImpl implements PersonCommitteeDao {

    private final NamedParameterJdbcTemplate jdbc;

    @Override
    public int createPersonCommittee(long personId, long committeeId) {
        String sql = """
                INSERT INTO person_committee
                    (person_id, committee_id)
                VALUES
                    (:person_id, :committee_id)
                """;
        MapSqlParameterSource params = parameters(personId, committeeId);
        return jdbc.update(sql, params);
    }

    @Override
    public int deletePersonCommittee(long personId, long committeeId) {
        String sql = """
                DELETE FROM person_committee
                WHERE
                    person_id = :person_id
                    AND committee_id = :committee_id
                """;
        MapSqlParameterSource params = parameters(personId, committeeId);
        return jdbc.update(sql, params);
    }

    private MapSqlParameterSource parameters(long personId, long committeeId) {
        return new MapSqlParameterSource()
                .addValue("person_id", personId)
                .addValue("committee_id", committeeId);
    }
}
