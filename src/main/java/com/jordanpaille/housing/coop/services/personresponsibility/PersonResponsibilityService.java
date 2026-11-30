package com.jordanpaille.housing.coop.services.personresponsibility;

public interface PersonResponsibilityService {

    boolean createPersonResponsibility(long personId, long responsibilityId);

    boolean deletePersonResponsibility(long personId, long responsibilityId);
}
