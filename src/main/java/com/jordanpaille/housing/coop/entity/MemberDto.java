package com.jordanpaille.housing.coop.entity;

import lombok.Builder;

@Builder
public record MemberDto(
        Long personId,
        Long apartmentId,
        String civicNumber,
        String firstName,
        String lastName,
        String phone,
        String email,
        boolean isMember,
        boolean hasEmail,
        String adminName,
        Long adminId,
        String committee,
        String responsibility,
        String responsibilityCommittee
) {
}
