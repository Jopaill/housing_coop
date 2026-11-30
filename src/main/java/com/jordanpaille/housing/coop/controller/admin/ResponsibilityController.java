package com.jordanpaille.housing.coop.controller.admin;

import com.jordanpaille.housing.coop.entity.CreateResponsibility;
import com.jordanpaille.housing.coop.services.responsibility.ResponsibilityService;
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
public class ResponsibilityController {

    private final ResponsibilityService responsibilityService;

    @PostMapping("/admin/responsibility-create")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> createResponsibility(@RequestBody CreateResponsibility createResponsibility) {
        log.info("Create responsibility {} for committee {}", createResponsibility.responsibilityName(), createResponsibility.committeeName());
        if (responsibilityService.createResponsibility(createResponsibility.responsibilityName(), createResponsibility.committeeName())) {
            return ResponseEntity.status(HttpStatus.CREATED).build();
        }
        return ResponseEntity.notFound().build();
    }
}
