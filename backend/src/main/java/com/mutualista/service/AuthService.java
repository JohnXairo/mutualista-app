package com.mutualista.service;

import com.mutualista.domain.Usuario;
import com.mutualista.domain.enums.EstadoPago;
import com.mutualista.domain.enums.EstadoPoliza;
import com.mutualista.domain.enums.EstadoSiniestro;
import com.mutualista.domain.enums.EstadoSocio;
import com.mutualista.domain.enums.RolUsuario;
import com.mutualista.dto.AuthDto;
import com.mutualista.dto.DashboardDto;
import com.mutualista.exception.BusinessException;
import com.mutualista.repository.*;
import com.mutualista.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class AuthService implements UserDetailsService {

    private final UsuarioRepository usuarioRepository;
    private final SocioRepository socioRepository;
    private final PolizaRepository polizaRepository;
    private final SiniestroRepository siniestroRepository;
    private final PagoRepository pagoRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final AuthenticationManager authenticationManager;

    public AuthService(UsuarioRepository usuarioRepository,
                       SocioRepository socioRepository,
                       PolizaRepository polizaRepository,
                       SiniestroRepository siniestroRepository,
                       PagoRepository pagoRepository,
                       PasswordEncoder passwordEncoder,
                       JwtUtil jwtUtil,
                       @Lazy AuthenticationManager authenticationManager) {
        this.usuarioRepository = usuarioRepository;
        this.socioRepository = socioRepository;
        this.polizaRepository = polizaRepository;
        this.siniestroRepository = siniestroRepository;
        this.pagoRepository = pagoRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
        this.authenticationManager = authenticationManager;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return usuarioRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado: " + username));
    }

    public AuthDto.LoginResponse login(AuthDto.LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));
        Usuario usuario = (Usuario) loadUserByUsername(request.getUsername());
        return AuthDto.LoginResponse.builder()
                .token(jwtUtil.generateToken(usuario))
                .username(usuario.getUsername())
                .rol(usuario.getRol())
                .socioId(usuario.getSocio() != null ? usuario.getSocio().getId() : null)
                .build();
    }

    @Transactional
    public void registrar(AuthDto.RegisterRequest request) {
        if (usuarioRepository.existsByUsername(request.getUsername()))
            throw new BusinessException("Username ya registrado: " + request.getUsername());
        Usuario usuario = Usuario.builder()
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .rol(request.getRol())
                .build();
        if (request.getSocioId() != null) {
            var socio = socioRepository.findById(request.getSocioId())
                    .orElseThrow(() -> new BusinessException("Socio no encontrado"));
            usuario.setSocio(socio);
        }
        usuarioRepository.save(usuario);
    }

    public DashboardDto getDashboard() {
        BigDecimal recaudado = pagoRepository.sumMontoRecaudado();
        return DashboardDto.builder()
                .totalSocios(socioRepository.count())
                .sociosActivos(socioRepository.countByEstado(EstadoSocio.ACTIVO))
                .totalPolizas(polizaRepository.count())
                .polizasVigentes(polizaRepository.countByEstado(EstadoPoliza.VIGENTE))
                .totalSiniestros(siniestroRepository.count())
                .siniestrosPendientes(siniestroRepository.countByEstado(EstadoSiniestro.PENDIENTE))
                .totalPagos(pagoRepository.count())
                .montoRecaudado(recaudado != null ? recaudado : BigDecimal.ZERO)
                .build();
    }
}
