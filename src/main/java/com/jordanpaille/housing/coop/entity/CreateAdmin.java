package com.jordanpaille.housing.coop.entity;

public record CreateAdmin(String adminName) {

    public CreateAdmin {
        if (adminName == null) {
            throw new IllegalArgumentException("Admin name is required");
        }
        if (adminName.length() > 30) {
            throw new IllegalArgumentException("Admin name must be 30 characters or fewer");
        }
    }
}
