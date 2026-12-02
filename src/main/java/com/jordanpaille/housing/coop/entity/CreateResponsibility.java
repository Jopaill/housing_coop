package com.jordanpaille.housing.coop.entity;

public record CreateResponsibility(String responsibilityName, String committeeName) {

    public CreateResponsibility {
        if (responsibilityName == null || committeeName == null) {
            throw new IllegalArgumentException("Responsibility name and committee name are required");
        }
        if (responsibilityName.length() > 25) {
            throw new IllegalArgumentException("Responsibility name must be 25 characters or fewer");
        }
    }
}
