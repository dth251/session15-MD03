package com.milktea.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AuthResponse {
    private String accessToken;
    private String refreshToken;
    private String email;
    private java.util.Set<com.milktea.entity.Role> roles;
}