
package com.planes.empleados_autenticacion.controller;

import com.planes.empleados_autenticacion.model.Empleado;
import com.planes.empleados_autenticacion.security.JwtUtil;
import com.planes.empleados_autenticacion.service.EmpleadoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @Autowired
    private EmpleadoService empleadoService;
    @Autowired
    private JwtUtil jwtUtil;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> loginRequest) {
        String correo = loginRequest.get("correo");
        String contrasena = loginRequest.get("contrasena");
        Optional<Empleado> empleadoOpt = empleadoService.getEmpleadoByCorreo(correo);
        if (empleadoOpt.isPresent()) {
            Empleado empleado = empleadoOpt.get();
            if (passwordEncoder.matches(contrasena, empleado.getPassword())) {
                String token = jwtUtil.generateToken(empleado.getCorreo(), empleado.getRol());
                return ResponseEntity.ok(Map.of("token", token));
            }
        }
        return ResponseEntity.status(401).body("Credenciales inválidas");
    }
}