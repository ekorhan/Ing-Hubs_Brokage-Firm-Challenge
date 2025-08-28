package com.nahrok.inghubs_brokagefirmchallenge.controller;

import com.nahrok.inghubs_brokagefirmchallenge.config.security.JwtUtil;
import com.nahrok.inghubs_brokagefirmchallenge.dto.http.LoginRequest;
import com.nahrok.inghubs_brokagefirmchallenge.entiy.CustomerEntity;
import com.nahrok.inghubs_brokagefirmchallenge.repository.CustomerRepository;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@AllArgsConstructor
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final CustomerRepository customerRepository;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            loginRequest.getUsername(),
                            loginRequest.getPassword()
                    )
            );

            UserDetails userDetails = (UserDetails) authentication.getPrincipal();
            CustomerEntity customer = customerRepository.findByUsername(userDetails.getUsername())
                    .orElseThrow(() -> new RuntimeException("Customer not found"));

            String token = jwtUtil.generateToken(userDetails.getUsername(), customer.getId(), customer.getRole());

            Map<String, Object> response = new HashMap<>();
            response.put("token", token);
            response.put("customerId", customer.getId());
            response.put("role", customer.getRole());

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Invalid credentials");
        }
    }
}