package com.jordanpaille.housing.coop.entity;

public record Responsibility(
        Long responsibilityId,
        String responsibilityName,
        Long committeeId,
        String committeeName
) {
}
