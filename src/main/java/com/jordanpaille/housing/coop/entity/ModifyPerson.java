package com.jordanpaille.housing.coop.entity;

public record ModifyPerson(
        String previousUsername,
        String newUsername,
        String newFirstName,
        String newLastName,
        String newPhone
) {
}
