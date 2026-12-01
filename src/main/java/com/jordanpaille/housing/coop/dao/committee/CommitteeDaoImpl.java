package com.jordanpaille.housing.coop.dao.committee;

import com.jordanpaille.housing.coop.entity.Committee;
import lombok.AllArgsConstructor;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@AllArgsConstructor
@Repository
public class CommitteeDaoImpl implements CommitteeDao {

    private final NamedParameterJdbcTemplate jdbc;

    @Override
    public List<Committee> getAllCommittees() {
        String sql = """
                SELECT committee_id, committee_name
                FROM committees
                ORDER BY committee_name
                """;

        return jdbc.query(sql, (rs, rowNum) -> new Committee(
                rs.getLong("committee_id"),
                rs.getString("committee_name")));
    }
}
