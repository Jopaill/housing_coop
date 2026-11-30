package com.jordanpaille.housing.coop.services.personcommittee;

import com.jordanpaille.housing.coop.dao.personcommittee.PersonCommitteeDao;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@AllArgsConstructor
@Service
public class PersonCommitteeServiceImpl implements PersonCommitteeService {

    private final PersonCommitteeDao personCommitteeDao;

    @Override
    @Transactional
    public boolean createPersonCommittee(long personId, long committeeId) {
        return personCommitteeDao.createPersonCommittee(personId, committeeId) == 1;
    }

    @Override
    @Transactional
    public boolean deletePersonCommittee(long personId, long committeeId) {
        return personCommitteeDao.deletePersonCommittee(personId, committeeId) == 1;
    }
}
