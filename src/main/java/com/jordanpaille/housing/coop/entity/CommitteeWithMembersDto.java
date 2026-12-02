package com.jordanpaille.housing.coop.entity;

import lombok.Builder;

@Builder
public record CommitteeWithMembersDto(
        Long committeeId,
        String committeeName,
        Long personId,
        String firstName,
        String lastName,
        Long responsibilityId,
        String responsibilityName,
        String adminName
) {
}
