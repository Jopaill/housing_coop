package com.jordanpaille.housing.coop.services.admin;

import com.jordanpaille.housing.coop.entity.Admin;

import java.util.List;

public interface AdminService {
    boolean createAdmin(String adminName);

    List<Admin> getAllAdmins();
}
