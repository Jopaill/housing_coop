package com.jordanpaille.housing.coop.services.personcommittee;

public interface PersonCommitteeService {

    boolean createPersonCommittee(long personId, long committeeId);

    boolean deletePersonCommittee(long personId, long committeeId);
}
