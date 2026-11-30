package com.jordanpaille.housing.coop.services.personresponsibility;

import com.jordanpaille.housing.coop.dao.personresponsibility.PersonResponsibilityDao;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@AllArgsConstructor
@Service
public class PersonResponsibilityServiceImpl implements PersonResponsibilityService {

    private final PersonResponsibilityDao personResponsibilityDao;

    @Override
    @Transactional
    public boolean createPersonResponsibility(long personId, long responsibilityId) {
        return personResponsibilityDao.createPersonResponsibility(personId, responsibilityId) == 1;
    }

    @Override
    @Transactional
    public boolean deletePersonResponsibility(long personId, long responsibilityId) {
        return personResponsibilityDao.deletePersonResponsibility(personId, responsibilityId) == 1;
    }
}
