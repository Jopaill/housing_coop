package com.jordanpaille.housing.coop.entity;

import java.util.List;

public record MemberDetails (
    Long personId,
    String firstName,
    String lastName,
    String phone,
    boolean hasEmail,
    String email,
    boolean isAdmin,
    String admin,
    List<CommitteeMember> committees,
    List<ResponsibilityMember> responsibilities) {

    public record CommitteeMember(
            Long committeeId,
            String committeeName,
            boolean isPartOfCommittee
    ) {
    }

    public record ResponsibilityMember(
            Long responsibilityId,
            String responsibilityName,
            Long committeeId,
            String committeeName,
            boolean hasResponsibility
    ) {
    }

}
