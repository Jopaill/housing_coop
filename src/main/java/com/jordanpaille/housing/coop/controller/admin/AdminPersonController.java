package com.jordanpaille.housing.coop.controller.admin;

import com.jordanpaille.housing.coop.entity.CreateAdminPerson;
import com.jordanpaille.housing.coop.entity.DeleteAdminPerson;
import com.jordanpaille.housing.coop.services.adminperson.AdminPersonService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@AllArgsConstructor
@RestController
public class AdminPersonController {

    private final AdminPersonService adminPersonService;

    @PostMapping("/admin/admin-person-create")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> createAdminPerson(@RequestBody CreateAdminPerson createAdminPerson) {
        log.info("Create admin {} association for person {}", createAdminPerson.adminId(), createAdminPerson.personId());
        if (adminPersonService.createAdminPerson(createAdminPerson.personId(), createAdminPerson.adminId())) {
            return ResponseEntity.status(HttpStatus.CREATED).build();
        }
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
    }

    @DeleteMapping("/admin/admin-person-delete")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteAdminPerson(@RequestBody DeleteAdminPerson deleteAdminPerson) {
        log.info("Delete admin {} from person {}", deleteAdminPerson.adminId(), deleteAdminPerson.personId());
        if (adminPersonService.deleteAdminPerson(deleteAdminPerson.personId(), deleteAdminPerson.adminId())) {
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}
