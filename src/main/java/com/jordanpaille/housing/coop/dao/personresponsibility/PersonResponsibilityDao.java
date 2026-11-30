package com.jordanpaille.housing.coop.dao.personresponsibility;

public interface PersonResponsibilityDao {

    int createPersonResponsibility(long personId, long responsibilityId);

    int deletePersonResponsibility(long personId, long responsibilityId);
}
