package com.jordanpaille.housing.coop.services.adminperson;

import com.jordanpaille.housing.coop.dao.adminperson.AdminPersonDao;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@AllArgsConstructor
@Service
public class AdminPersonServiceImpl implements AdminPersonService {

    private final AdminPersonDao adminPersonDao;

    @Override
    @Transactional
    public boolean createAdminPerson(long personId, long adminId) {
        return adminPersonDao.createAdminPerson(personId, adminId) == 1;
    }

    @Override
    @Transactional
    public boolean deleteAdminPerson(long personId, long adminId) {
        return adminPersonDao.deleteAdminPerson(personId, adminId) == 1;
    }
}
