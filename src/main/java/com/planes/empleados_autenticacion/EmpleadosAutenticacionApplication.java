package com.planes.empleados_autenticacion;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class EmpleadosAutenticacionApplication {

	public static void main(String[] args) {
		SpringApplication.run(EmpleadosAutenticacionApplication.class, args);
	}

	@org.springframework.context.annotation.Bean
	public org.springframework.boot.CommandLineRunner initAdmin(com.planes.empleados_autenticacion.service.EmpleadoService empleadoService) {
		return args -> {
			String correoAdmin = "admin@tigo.com";
			if (empleadoService.getEmpleadoByCorreo(correoAdmin).isEmpty()) {
				com.planes.empleados_autenticacion.model.Empleado admin = new com.planes.empleados_autenticacion.model.Empleado();
				admin.setNombre("Admin");
				admin.setApellido("Tigo");
				admin.setCorreo(correoAdmin);
				admin.setPassword("admin123");
				admin.setRol("ADMIN");
				empleadoService.saveEmpleado(admin);
				System.out.println("Usuario admin creado automáticamente.");
			} else {
				System.out.println("Usuario admin ya existe.");
			}
		};
	}

}
