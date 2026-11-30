package com.jordanpaille.housing.coop.entity;

public record CreatePerson(
        String username,
        String firstName,
        String lastName,
        String phone
) {
}
