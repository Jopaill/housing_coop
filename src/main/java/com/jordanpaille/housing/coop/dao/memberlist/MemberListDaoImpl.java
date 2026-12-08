package com.jordanpaille.housing.coop.dao.memberlist;

import com.jordanpaille.housing.coop.entity.CommitteeWithMembersDto;
import com.jordanpaille.housing.coop.entity.Contact;
import com.jordanpaille.housing.coop.entity.MemberDto;
import lombok.AllArgsConstructor;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.*;

@AllArgsConstructor
@Repository
public class MemberListDaoImpl implements MemberListDao {

    private final NamedParameterJdbcTemplate jdbc;

    @Override
    public List<MemberDto> getMemberList() {
        String sql = """
                SELECT
                    p.person_id,
                    a.apartment_id,
                    a.civic_number,
                    p.first_name,
                    p.last_name,
                    p.phone,
                    p.username AS "email",
                    p.is_member,
                    p.has_email,
                    admin.admin_name,
                    admin.admin_id,
                    c.committee_name,
                    r.responsibility_name,
                    c2.committee_name AS "responsibility_committee"
                FROM
                    apartments a
                    LEFT JOIN person_apartment pa ON a.apartment_id = pa.apartment_id
                    LEFT JOIN persons p ON pa.person_id = p.person_id
                    LEFT JOIN admin_person ap ON p.person_id = ap.person_id
                    LEFT JOIN admins admin ON ap.admin_id = admin.admin_id
                    LEFT JOIN person_committee pc ON p.person_id = pc.person_id
                    LEFT JOIN committees c ON pc.committee_id = c.committee_id
                    LEFT JOIN person_responsibility pr ON p.person_id = pr.person_id
                    LEFT JOIN responsibilities r ON pr.responsibility_id = r.responsibility_id
                    LEFT JOIN committees c2 ON r.committee_id = c2.committee_id
                ORDER BY a.civic_number
                """;

        return jdbc.query(sql, rs -> {
            List<MemberDto> memberListToReturn = new ArrayList<>();

            while (rs.next()) {
                MemberDto memberDto = MemberDto.builder()
                        .personId(rs.getObject("person_id", Long.class))
                        .apartmentId(rs.getObject("apartment_id", Long.class))
                        .civicNumber(rs.getString("civic_number"))
                        .firstName(rs.getString("first_name"))
                        .lastName(rs.getString("last_name"))
                        .phone(rs.getString("phone"))
                        .email(rs.getString("email"))
                        .isMember(rs.getBoolean("is_member")) // Note: getBoolean results to 'false' when value is null (see getBoolean() docs)
                        .hasEmail(rs.getBoolean("has_email")) // Note: getBoolean results to 'false' when value is null (see getBoolean() docs)
                        .adminName(rs.getString("admin_name"))
                        .adminId(rs.getObject("admin_id", Long.class))
                        .committee(rs.getString("committee_name"))
                        .responsibility(rs.getString("responsibility_name"))
                        .responsibilityCommittee(rs.getString("responsibility_committee"))
                        .build();
                memberListToReturn.add(memberDto);
            }
            return memberListToReturn;
        });
    }

    @Override
    public List<MemberDto> getMembersWithoutApartment() {
        String sql = """
                SELECT
                    p.person_id,
                    CAST(NULL AS BIGINT) AS apartment_id,
                    CAST(NULL AS VARCHAR(8)) AS civic_number,
                    p.first_name,
                    p.last_name,
                    p.phone,
                    p.username AS "email",
                    p.is_member,
                    p.has_email
                FROM persons p
                WHERE p.is_member = TRUE
                  AND NOT EXISTS (
                      SELECT 1
                      FROM person_apartment pa
                      WHERE pa.person_id = p.person_id
                  )
                ORDER BY p.last_name, p.first_name
                """;

        return jdbc.query(sql, rs -> {
            List<MemberDto> memberListToReturn = new ArrayList<>();

            while (rs.next()) {
                MemberDto memberDto = MemberDto.builder()
                        .personId(rs.getObject("person_id", Long.class))
                        .apartmentId(rs.getObject("apartment_id", Long.class))
                        .civicNumber(rs.getString("civic_number"))
                        .firstName(rs.getString("first_name"))
                        .lastName(rs.getString("last_name"))
                        .phone(rs.getString("phone"))
                        .email(rs.getString("email"))
                        .isMember(rs.getBoolean("is_member"))
                        .hasEmail(rs.getBoolean("has_email"))
                        .build();
                memberListToReturn.add(memberDto);
            }
            return memberListToReturn;
        });
    }

    @Override
    public List<CommitteeWithMembersDto> getCommitteeWithMembers() {
        String sql = """
                (
                    SELECT
                        c.committee_id,
                        c.committee_name,
                        p.person_id,
                        p.first_name,
                        p.last_name,
                        r.responsibility_id,
                        r.responsibility_name,
                        a.admin_name
                    FROM
                        committees c
                        JOIN person_committee pc on c.committee_id = pc.committee_id
                        JOIN persons p on pc.person_id = p.person_id
                        LEFT JOIN person_responsibility pr on p.person_id = pr.person_id
                        LEFT JOIN responsibilities r on pr.responsibility_id = r.responsibility_id AND r.committee_id = c.committee_id
                        LEFT JOIN admin_person ap on p.person_id = ap.person_id
                        LEFT JOIN admins a on ap.admin_id = a.admin_id
                        JOIN person_apartment pa on p.person_id = pa.person_id\s
                )
                UNION
                (
                    SELECT
                        c.committee_id,
                        c.committee_name,
                        p.person_id,
                        p.first_name,
                        p.last_name,
                        r.responsibility_id,
                        r.responsibility_name,
                        a.admin_name
                    FROM
                        committees c
                        JOIN responsibilities r on c.committee_id = r.committee_id
                        JOIN person_responsibility pr on r.responsibility_id = pr.responsibility_id
                        JOIN persons p ON pr.person_id = p.person_id
                        LEFT JOIN admin_person ap on p.person_id = ap.person_id
                        LEFT JOIN admins a on ap.admin_id = a.admin_id
                        JOIN person_apartment pa on p.person_id = pa.person_id
                )
                """;

        return jdbc.query(sql, rs -> {
            List<CommitteeWithMembersDto> committeeWithMembers = new ArrayList<>();

            while (rs.next()) {
                CommitteeWithMembersDto committeeMember = CommitteeWithMembersDto.builder()
                        .committeeId(rs.getLong("committee_id"))
                        .committeeName(rs.getString("committee_name"))
                        .personId(rs.getLong("person_id"))
                        .firstName(rs.getString("first_name"))
                        .lastName(rs.getString("last_name"))
                        .responsibilityId(rs.getObject("responsibility_id", Long.class))
                        .responsibilityName(rs.getString("responsibility_name"))
                        .adminName(rs.getString("admin_name"))
                        .build();
                committeeWithMembers.add(committeeMember);
            }
            return committeeWithMembers;
        });
    }

    @Override
    public List<Contact> getContacts() {
        String sql = """
                SELECT
                    c.contact_id,
                    c.contact_name,
                    c.contact_description,
                    c.contact_email
                FROM
                    contacts c
                ORDER BY c.contact_name
                """;

        return jdbc.query(sql, rs -> {
            List<Contact> contacts = new ArrayList<>();

            while (rs.next()) {
                Contact contact = Contact.builder()
                        .contactId(rs.getObject("contact_id", Long.class))
                        .name(rs.getString("contact_name"))
                        .description(rs.getString("contact_description"))
                        .email(rs.getString("contact_email"))
                        .build();
                contacts.add(contact);
            }
            return contacts;
        });
    }
}



















