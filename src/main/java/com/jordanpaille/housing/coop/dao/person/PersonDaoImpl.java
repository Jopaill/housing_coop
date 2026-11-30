package com.jordanpaille.housing.coop.dao.person;

import com.jordanpaille.housing.coop.entity.CreatePerson;
import com.jordanpaille.housing.coop.entity.ModifyPerson;
import com.jordanpaille.housing.coop.entity.PersonName;
import lombok.AllArgsConstructor;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@AllArgsConstructor
@Repository
public class PersonDaoImpl implements PersonDao {

    private final NamedParameterJdbcTemplate jdbc;

    @Override
    public Optional<PersonName> findMemberNameByUsername(String username) {
        String sql = """
                SELECT
                    first_name,
                    last_name
                FROM
                    persons
                WHERE
                    username = :username
                    AND is_member = TRUE
                """;
        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("username", username);

        return jdbc.query(sql, params, rs -> {
            if (!rs.next()) {
                return Optional.empty();
            }

            PersonName personName = new PersonName(
                    rs.getString("first_name"),
                    rs.getString("last_name")
            );
            if (rs.next()) {
                throw new IllegalStateException("More than one member is associated with the authenticated username");
            }

            return Optional.of(personName);
        });
    }

    @Override
    public int createPerson(CreatePerson createPerson) {
        String sql = """
                INSERT INTO persons
                    (username, first_name, last_name, phone, is_member, has_email)
                VALUES
                   (:username, :first_name, :last_name, :phone, :is_member, :has_email)
                """;
        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("username", createPerson.username())
                .addValue("first_name", createPerson.firstName())
                .addValue("last_name", createPerson.lastName())
                .addValue("phone", createPerson.phone())
                .addValue("is_member", true)
                .addValue("has_email", true);

        return jdbc.update(sql, params);
    }

    @Override
    public int modifyPerson(ModifyPerson modifyPerson) {
        String sql = """
                UPDATE persons
                SET first_name = COALESCE(:first_name, first_name),
                    last_name = COALESCE(:last_name, last_name),
                    phone = COALESCE(:phone, phone)
                WHERE username = :previous_username
                """;
        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("previous_username", modifyPerson.previousUsername())
                .addValue("first_name", modifyPerson.newFirstName())
                .addValue("last_name", modifyPerson.newLastName())
                .addValue("phone", modifyPerson.newPhone());
        return jdbc.update(sql, params);
    }
}
