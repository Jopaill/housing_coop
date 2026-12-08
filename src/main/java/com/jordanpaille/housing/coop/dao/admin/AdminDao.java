package com.jordanpaille.housing.coop.dao.admin;

import com.jordanpaille.housing.coop.entity.Admin;

import java.util.List;

public interface AdminDao {
    int createAdmin(String adminName);

    List<Admin> getAllAdmins();
}
