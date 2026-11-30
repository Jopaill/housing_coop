package com.jordanpaille.housing.coop.controller.admin;

import com.jordanpaille.housing.coop.entity.CreatePerson;
import com.jordanpaille.housing.coop.entity.DeletePerson;
import com.jordanpaille.housing.coop.entity.ModifyPerson;
import com.jordanpaille.housing.coop.services.person.PersonService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@AllArgsConstructor
@RestController
public class PersonController {

    private final PersonService personService;

    @PostMapping("/admin/person-create")
    @PreAuthorize("hasRole('ADMIN')")
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<Void> createPerson(@RequestBody CreatePerson createPerson) {
        CreatePerson normalizedCreatePerson = new CreatePerson(
                createPerson.username().toLowerCase(),
                createPerson.firstName(),
                createPerson.lastName(),
                createPerson.phone());
        log.info("Create Person {}", normalizedCreatePerson);
        if (personService.createPerson(normalizedCreatePerson)) {
            return ResponseEntity.status(HttpStatus.CREATED).build();
        }
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
    }

    @DeleteMapping("/admin/person-delete")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deletePerson(@RequestBody DeletePerson deletePerson) {
        String username = deletePerson.username().toLowerCase();
        log.info("Delete Person for user {}", username);
        if (personService.deletePerson(username)) {
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }

    @PutMapping("/admin/person-modify")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> modifyPerson(@RequestBody ModifyPerson modifyPerson) {
        ModifyPerson normalizedModifyPerson = new ModifyPerson(
                modifyPerson.previousUsername().toLowerCase(),
                modifyPerson.newUsername() == null ? null : modifyPerson.newUsername().toLowerCase(),
                modifyPerson.newFirstName(),
                modifyPerson.newLastName(),
                modifyPerson.newPhone());
        log.info("Modify Person {}", normalizedModifyPerson);
        if (personService.modifyPerson(normalizedModifyPerson)) {
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}
