package com.jordanpaille.housing.coop.services.memberlist;

import com.jordanpaille.housing.coop.entity.CommitteeWithMembersDoc;
import com.jordanpaille.housing.coop.entity.CommitteeWithMembersDto;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@Service
public class CommitteeMemberTransformer {

    List<CommitteeWithMembersDoc> transformCommitteeMemberList(List<CommitteeWithMembersDto> committeeMemberDtoList) {
        Objects.requireNonNull(committeeMemberDtoList, "committeeMemberDtoList must not be null");

        Map<Long, CommitteeAccumulator> committees = new LinkedHashMap<>();
        for (CommitteeWithMembersDto dto : committeeMemberDtoList) {
            CommitteeAccumulator committee = committees.computeIfAbsent(
                    dto.committeeId(),
                    ignored -> new CommitteeAccumulator(dto.committeeId(), dto.committeeName())
            );
            committee.add(dto);
        }

        List<CommitteeWithMembersDoc> documents = new ArrayList<>(committees.size());
        for (CommitteeAccumulator committee : committees.values()) {
            documents.add(committee.toDocument());
        }
        return documents;
    }

    private static class CommitteeAccumulator {
        private final Long committeeId;
        private final String committeeName;
        private final Map<Long, MemberAccumulator> members = new LinkedHashMap<>();

        private CommitteeAccumulator(Long committeeId, String committeeName) {
            this.committeeId = committeeId;
            this.committeeName = committeeName;
        }

        private void add(CommitteeWithMembersDto dto) {
            MemberAccumulator member = members.computeIfAbsent(
                    dto.personId(),
                    ignored -> new MemberAccumulator(dto.personId(), dto.firstName(), dto.lastName())
            );
            member.add(dto);
        }

        private CommitteeWithMembersDoc toDocument() {
            List<CommitteeWithMembersDoc.MemberWithResponsibilities> memberDocuments =
                    new ArrayList<>(members.size());
            for (MemberAccumulator member : members.values()) {
                memberDocuments.add(member.toDocument());
            }
            memberDocuments.sort(Comparator.comparing(
                    CommitteeWithMembersDoc.MemberWithResponsibilities::isAdmin
            ).reversed());
            return new CommitteeWithMembersDoc(committeeId, committeeName, memberDocuments);
        }
    }

    private static class MemberAccumulator {
        private final Long personId;
        private final String fullName;
        private boolean isAdmin;
        private final Map<Long, CommitteeWithMembersDoc.SimpleResponsibility> responsibilities =
                new LinkedHashMap<>();

        private MemberAccumulator(Long personId, String firstName, String lastName) {
            this.personId = personId;
            this.fullName = joinName(firstName, lastName);
        }

        private static String joinName(String firstName, String lastName) {
            if (firstName == null) {
                return lastName == null ? "" : lastName;
            }
            return lastName == null ? firstName : firstName + " " + lastName;
        }

        private void add(CommitteeWithMembersDto dto) {
            isAdmin |= dto.adminName() != null;
            if (dto.responsibilityId() != null) {
                responsibilities.putIfAbsent(
                        dto.responsibilityId(),
                        new CommitteeWithMembersDoc.SimpleResponsibility(
                                dto.responsibilityId(),
                                dto.responsibilityName()
                        )
                );
            }
        }

        private CommitteeWithMembersDoc.MemberWithResponsibilities toDocument() {
            return new CommitteeWithMembersDoc.MemberWithResponsibilities(
                    personId,
                    fullName,
                    isAdmin,
                    new ArrayList<>(responsibilities.values())
            );
        }
    }
}
