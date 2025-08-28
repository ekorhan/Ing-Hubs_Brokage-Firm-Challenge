package com.nahrok.inghubs_brokagefirmchallenge.dto.http;

import lombok.Data;

@Data
public class LoginRequest {
    private String username;
    private String password;
}
