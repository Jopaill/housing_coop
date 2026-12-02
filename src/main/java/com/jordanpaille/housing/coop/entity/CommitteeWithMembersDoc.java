package com.jordanpaille.housing.coop.entity;

import java.util.List;

public record CommitteeWithMembersDoc(
        Long committeeId,
        String committeeName,
        List<MemberWithResponsibilities> responsibilities
){
    public record MemberWithResponsibilities (
            Long personId,
            String fullName,
            boolean isAdmin,
            List<SimpleResponsibility> responsibilities
    ) {

    }

    public record SimpleResponsibility (
            Long responsibilityId,
            String responsibilityName
    ) {

    }

}
