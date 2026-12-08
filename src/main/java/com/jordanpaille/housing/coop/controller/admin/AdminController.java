package com.jordanpaille.housing.coop.controller.admin;

import com.jordanpaille.housing.coop.entity.CreateAdmin;
import com.jordanpaille.housing.coop.services.admin.AdminService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@AllArgsConstructor
@RestController
public class AdminController {

    private final AdminService adminService;

    @PostMapping("/admin/admin-create")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> createAdmin(@RequestBody CreateAdmin createAdmin) {
        log.info("Create admin {}", createAdmin.adminName());
        if (adminService.createAdmin(createAdmin.adminName())) {
            return ResponseEntity.status(HttpStatus.CREATED).build();
        }
        return ResponseEntity.notFound().build();
    }
}
