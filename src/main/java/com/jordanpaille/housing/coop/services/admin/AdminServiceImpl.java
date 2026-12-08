package com.jordanpaille.housing.coop.services.admin;

import com.jordanpaille.housing.coop.dao.admin.AdminDao;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@AllArgsConstructor
@Service
public class AdminServiceImpl implements AdminService {

    private final AdminDao adminDao;

    @Override
    @Transactional
    public boolean createAdmin(String adminName) {
        return adminDao.createAdmin(adminName) == 1;
    }
}
