package com.cibertec.authservice.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.cibertec.authservice.dto.AuthResponse;
import com.cibertec.authservice.dto.LoginRequest;
import com.cibertec.authservice.dto.RegisterRequest;
import com.cibertec.authservice.model.Empleado;
import com.cibertec.authservice.repository.EmpleadoRepository;
import com.cibertec.authservice.security.JwtService;

@Service
public class AuthService {

	private final EmpleadoRepository repository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(EmpleadoRepository repository,
                       PasswordEncoder passwordEncoder,
                       JwtService jwtService) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public String registrar(RegisterRequest request) {

        Empleado empleado = new Empleado();
        empleado.setNombre(request.getNombre());
        empleado.setUsername(request.getUsername());
        empleado.setPassword(passwordEncoder.encode(request.getPassword()));

        repository.save(empleado);

        return "Empleado registrado correctamente";
    }

    public AuthResponse login(LoginRequest request) {

        Empleado empleado = repository.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        boolean passwordValido = passwordEncoder.matches(
                request.getPassword(),
                empleado.getPassword()
        );

        if (!passwordValido) {
            throw new RuntimeException("Credenciales incorrectas");
        }

        String token = jwtService.generarToken(empleado.getUsername());

        return new AuthResponse(token);
    }
}
