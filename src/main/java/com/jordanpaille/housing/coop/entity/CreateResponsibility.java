package com.jordanpaille.housing.coop.entity;

public record CreateResponsibility(String responsibilityName, String committeeName) {

    public CreateResponsibility {
        if (responsibilityName == null || committeeName == null) {
            throw new IllegalArgumentException("Responsibility name and committee name are required");
        }
    }
}
