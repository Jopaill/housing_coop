package com.jordanpaille.housing.coop.services.admin;

import com.jordanpaille.housing.coop.dao.admin.AdminDao;
import com.jordanpaille.housing.coop.entity.Admin;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@AllArgsConstructor
@Service
public class AdminServiceImpl implements AdminService {

    private final AdminDao adminDao;

    @Override
    @Transactional
    public boolean createAdmin(String adminName) {
        return adminDao.createAdmin(adminName) == 1;
    }

    @Override
    public List<Admin> getAllAdmins() {
        return adminDao.getAllAdmins();
    }
}
