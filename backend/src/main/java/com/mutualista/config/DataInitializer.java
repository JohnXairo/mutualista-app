package com.mutualista.config;

import com.mutualista.domain.Usuario;
import com.mutualista.domain.enums.RolUsuario;
import com.mutualista.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (!usuarioRepository.existsByUsername("admin")) {
            usuarioRepository.save(Usuario.builder()
                    .username("admin")
                    .password(passwordEncoder.encode("admin123"))
                    .rol(RolUsuario.ADMIN)
                    .build());
            log.info("Usuario admin creado");
        }
        if (!usuarioRepository.existsByUsername("asesor1")) {
            usuarioRepository.save(Usuario.builder()
                    .username("asesor1")
                    .password(passwordEncoder.encode("asesor123"))
                    .rol(RolUsuario.ASESOR)
                    .build());
            log.info("Usuario asesor1 creado");
        }
    }
}
