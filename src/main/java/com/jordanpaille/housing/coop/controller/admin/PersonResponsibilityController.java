package com.jordanpaille.housing.coop.controller.admin;

import com.jordanpaille.housing.coop.entity.CreatePersonResponsibility;
import com.jordanpaille.housing.coop.entity.DeletePersonResponsibility;
import com.jordanpaille.housing.coop.services.personresponsibility.PersonResponsibilityService;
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
public class PersonResponsibilityController {

    private final PersonResponsibilityService personResponsibilityService;

    @PostMapping("/admin/person-responsibility-create")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> createPersonResponsibility(@RequestBody CreatePersonResponsibility createPersonResponsibility) {
        log.info("Create responsibility {} association for person {}", createPersonResponsibility.responsibilityId(), createPersonResponsibility.personId());
        if (personResponsibilityService.createPersonResponsibility(createPersonResponsibility.personId(), createPersonResponsibility.responsibilityId())) {
            return ResponseEntity.status(HttpStatus.CREATED).build();
        }
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
    }

    @DeleteMapping("/admin/person-responsibility-delete")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deletePersonResponsibility(@RequestBody DeletePersonResponsibility deletePersonResponsibility) {
        log.info("Delete responsibility {} from person {}", deletePersonResponsibility.responsibilityId(), deletePersonResponsibility.personId());
        if (personResponsibilityService.deletePersonResponsibility(deletePersonResponsibility.personId(), deletePersonResponsibility.responsibilityId())) {
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}
