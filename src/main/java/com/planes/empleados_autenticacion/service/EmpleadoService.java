package com.planes.empleados_autenticacion.service;

import com.planes.empleados_autenticacion.model.Empleado;
import com.planes.empleados_autenticacion.repository.EmpleadoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmpleadoService {

    @Autowired
    private EmpleadoRepository empleadoRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public List<Empleado> getAllEmpleados() {
        return empleadoRepository.findAll();
    }

    public Optional<Empleado> getEmpleadoById(Long id) {
        return empleadoRepository.findById(id);
    }

    public Optional<Empleado> getEmpleadoByCorreo(String correo) {
        return empleadoRepository.findByCorreo(correo);
    }

    public Empleado saveEmpleado(Empleado empleado) {
        // Cifrar la contraseña antes de guardarla
        empleado.setPassword(passwordEncoder.encode(empleado.getPassword()));
        return empleadoRepository.save(empleado);
    }

    public void deleteEmpleado(Long id) {
        empleadoRepository.deleteById(id);
    }
}