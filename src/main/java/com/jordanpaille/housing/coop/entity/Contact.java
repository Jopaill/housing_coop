package com.jordanpaille.housing.coop.entity;

import lombok.Builder;

@Builder
public record Contact(
        Long contactId,
        String name,
        String description,
        String email
) {
}
