package com.jordanpaille.housing.coop.controller.admin;

import com.jordanpaille.housing.coop.entity.CreatePersonApartment;
import com.jordanpaille.housing.coop.entity.DeletePersonApartment;
import com.jordanpaille.housing.coop.services.personapartment.PersonApartmentService;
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
public class PersonApartmentController {

    private final PersonApartmentService personApartmentService;

    @PostMapping("/admin/person-apartment-create")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> createPersonApartment(@RequestBody CreatePersonApartment createPersonApartment) {
        log.info("Create apartment {} association for person {}", createPersonApartment.apartmentId(), createPersonApartment.personId());
        if (personApartmentService.createPersonApartment(createPersonApartment.personId(), createPersonApartment.apartmentId())) {
            return ResponseEntity.status(HttpStatus.CREATED).build();
        }
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
    }

    @DeleteMapping("/admin/person-apartment-delete")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deletePersonApartment(@RequestBody DeletePersonApartment deletePersonApartment) {
        log.info("Delete apartment {} from person {}", deletePersonApartment.apartmentId(), deletePersonApartment.personId());
        if (personApartmentService.deletePersonApartment(deletePersonApartment.personId(), deletePersonApartment.apartmentId())) {
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}
