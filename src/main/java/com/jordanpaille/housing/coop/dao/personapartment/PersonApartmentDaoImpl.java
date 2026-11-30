package com.jordanpaille.housing.coop.dao.personapartment;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

@Slf4j
@Repository
@AllArgsConstructor
public class PersonApartmentDaoImpl implements PersonApartmentDao {

    private final NamedParameterJdbcTemplate jdbc;

    @Override
    public int createPersonApartment(long personId, long apartmentId) {
        String sql = """
                INSERT INTO person_apartment (person_id, apartment_id)
                VALUES (:person_id, :apartment_id)
                """;
        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("person_id", personId)
                .addValue("apartment_id", apartmentId);
        return jdbc.update(sql, params);
    }

    @Override
    public int deletePersonApartment(long personId, long apartmentId) {
        String sql = """
                DELETE FROM person_apartment
                WHERE person_id = :person_id
                  AND apartment_id = :apartment_id
                """;
        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("person_id", personId)
                .addValue("apartment_id", apartmentId);
        return jdbc.update(sql, params);
    }
}
