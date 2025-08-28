package com.nahrok.inghubs_brokagefirmchallenge.controller;

import com.nahrok.inghubs_brokagefirmchallenge.service.AdminService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin")
@AllArgsConstructor
public class AdminController {

    private final AdminService adminService;

    @PostMapping("/match-order/{orderId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> matchOrder(@PathVariable Long orderId) {
        adminService.matchOrder(orderId);
        return ResponseEntity.ok().build();
    }
}