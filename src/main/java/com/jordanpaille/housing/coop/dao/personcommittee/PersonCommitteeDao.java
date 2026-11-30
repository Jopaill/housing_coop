package com.jordanpaille.housing.coop.dao.personcommittee;

public interface PersonCommitteeDao {

    int createPersonCommittee(long personId, long committeeId);

    int deletePersonCommittee(long personId, long committeeId);
}
