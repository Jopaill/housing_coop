package com.jordanpaille.housing.coop.dao.member;

import com.jordanpaille.housing.coop.entity.MemberDetails;
import lombok.AllArgsConstructor;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@AllArgsConstructor
public class MemberDaoImpl implements MemberDao {

    private final NamedParameterJdbcTemplate jdbc;

    @Override
    public Optional<MemberDetails> getMemberDetails(Long personId) {
        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("person_id", personId);

        String memberSql = """
                SELECT
                    p.person_id,
                    p.first_name,
                    p.last_name,
                    p.phone,
                    p.has_email,
                    p.username AS email,
                    EXISTS (
                        SELECT 1
                        FROM authorities auth
                        WHERE auth.username = p.username
                          AND auth.authority = 'ROLE_ADMIN'
                    ) AS is_admin,
                    (
                        SELECT MIN(a.admin_name)
                        FROM admin_person ap
                        JOIN admins a ON a.admin_id = ap.admin_id
                        WHERE ap.person_id = p.person_id
                    ) AS admin
                FROM persons p
                WHERE p.person_id = :person_id
                """;

        Optional<MemberProfile> profile = jdbc.query(memberSql, params, rs -> {
            if (!rs.next()) {
                return Optional.empty();
            }

            return Optional.of(new MemberProfile(
                    rs.getObject("person_id", Long.class),
                    rs.getString("first_name"),
                    rs.getString("last_name"),
                    rs.getString("phone"),
                    rs.getBoolean("has_email"),
                    rs.getString("email"),
                    rs.getBoolean("is_admin"),
                    rs.getString("admin")));
        });

        if (profile.isEmpty()) {
            return Optional.empty();
        }

        MemberProfile member = profile.get();
        List<MemberDetails.CommitteeMember> committees = jdbc.query("""
                SELECT
                    c.committee_id,
                    c.committee_name,
                    EXISTS (
                        SELECT 1
                        FROM person_committee pc
                        WHERE pc.person_id = :person_id
                          AND pc.committee_id = c.committee_id
                    ) AS is_part_of_committee
                FROM committees c
                ORDER BY c.committee_name
                """, params, (rs, rowNum) -> new MemberDetails.CommitteeMember(
                rs.getObject("committee_id", Long.class),
                rs.getString("committee_name"),
                rs.getBoolean("is_part_of_committee")));

        List<MemberDetails.ResponsibilityMember> responsibilities = jdbc.query("""
                SELECT
                    r.responsibility_id,
                    r.responsibility_name,
                    c.committee_id,
                    c.committee_name,
                    EXISTS (
                        SELECT 1
                        FROM person_responsibility pr
                        WHERE pr.person_id = :person_id
                          AND pr.responsibility_id = r.responsibility_id
                    ) AS has_responsibility
                FROM responsibilities r
                LEFT JOIN committees c ON c.committee_id = r.committee_id
                ORDER BY c.committee_name, r.responsibility_name
                """, params, (rs, rowNum) -> new MemberDetails.ResponsibilityMember(
                rs.getObject("responsibility_id", Long.class),
                rs.getString("responsibility_name"),
                rs.getObject("committee_id", Long.class),
                rs.getString("committee_name"),
                rs.getBoolean("has_responsibility")));

        return Optional.of(new MemberDetails(
                member.personId(),
                member.firstName(),
                member.lastName(),
                member.phone(),
                member.hasEmail(),
                member.email(),
                member.isAdmin(),
                member.admin(),
                committees,
                responsibilities));
    }

    private record MemberProfile(
            Long personId,
            String firstName,
            String lastName,
            String phone,
            boolean hasEmail,
            String email,
            boolean isAdmin,
            String admin) {
    }
}
