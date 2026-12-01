package com.jordanpaille.housing.coop.dao.apartment;

import com.jordanpaille.housing.coop.entity.ApartmentDto;
import lombok.AllArgsConstructor;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@AllArgsConstructor
@Repository
public class ApartmentDaoImpl implements ApartmentDao {

    private final NamedParameterJdbcTemplate jdbc;

    @Override
    public List<ApartmentDto> getEmptyApartments() {
        String sql = """
                SELECT
                    a.civic_number,
                    a.apartment_id
                FROM apartments a
                WHERE NOT EXISTS (
                    SELECT 1
                    FROM person_apartment pa
                    WHERE pa.apartment_id = a.apartment_id
                )
                ORDER BY a.civic_number
                """;

        return jdbc.query(sql, (rs, _) -> new ApartmentDto(
                rs.getString("civic_number"),
                rs.getLong("apartment_id")));
    }
}
