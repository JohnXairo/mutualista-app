package com.mutualista.dto;

import com.mutualista.domain.enums.RolUsuario;
import jakarta.validation.constraints.*;
import lombok.*;

public class AuthDto {

    @Getter @Setter @NoArgsConstructor @AllArgsConstructor
    public static class LoginRequest {
        @NotBlank
        private String username;
        @NotBlank
        private String password;
    }

    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class LoginResponse {
        private String token;
        private String username;
        private RolUsuario rol;
        private Long socioId;
    }

    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class RegisterRequest {
        @NotBlank @Size(max = 100)
        private String username;
        @NotBlank @Size(min = 6, max = 100)
        private String password;
        @NotNull
        private RolUsuario rol;
        private Long socioId;
    }
}
