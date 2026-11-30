package com.jordanpaille.housing.coop.controller.admin;

import com.jordanpaille.housing.coop.entity.CreatePersonCommittee;
import com.jordanpaille.housing.coop.entity.DeletePersonCommittee;
import com.jordanpaille.housing.coop.services.personcommittee.PersonCommitteeService;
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
public class PersonCommitteeController {

    private final PersonCommitteeService personCommitteeService;

    @PostMapping("/admin/person-committee-create")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> createPersonCommittee(@RequestBody CreatePersonCommittee createPersonCommittee) {
        log.info("Create committee {} association for person {}", createPersonCommittee.committeeId(), createPersonCommittee.personId());
        if (personCommitteeService.createPersonCommittee(createPersonCommittee.personId(), createPersonCommittee.committeeId())) {
            return ResponseEntity.status(HttpStatus.CREATED).build();
        }
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
    }

    @DeleteMapping("/admin/person-committee-delete")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deletePersonCommittee(@RequestBody DeletePersonCommittee deletePersonCommittee) {
        log.info("Delete committee {} from person {}", deletePersonCommittee.committeeId(), deletePersonCommittee.personId());
        if (personCommitteeService.deletePersonCommittee(deletePersonCommittee.personId(), deletePersonCommittee.committeeId())) {
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}
