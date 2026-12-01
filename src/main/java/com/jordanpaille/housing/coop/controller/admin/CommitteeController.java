package com.jordanpaille.housing.coop.controller.admin;

import com.jordanpaille.housing.coop.entity.Committee;
import com.jordanpaille.housing.coop.services.committee.CommitteeService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Slf4j
@AllArgsConstructor
@RestController
public class CommitteeController {

    private final CommitteeService committeeService;

    @GetMapping("/admin/committees")
    @PreAuthorize("hasRole('ADMIN')")
    public List<Committee> getCommittees() {
        return committeeService.getAllCommittees();
    }
}
