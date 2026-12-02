package com.jordanpaille.housing.coop.entity;

import com.fasterxml.jackson.annotation.JsonProperty;

public record GetMemberDetailsRequest(
        @JsonProperty("person_id") Long personId
) {
}
