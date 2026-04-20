package com.mycompany.imperiumcross;

import com.mycompany.imperiumcross.model.Persona;
import com.mycompany.imperiumcross.model.Roles;
import com.mycompany.imperiumcross.model.Usuarios;
import com.mycompany.imperiumcross.repository.PersonaRepository;
import com.mycompany.imperiumcross.repository.RolRepository;
import com.mycompany.imperiumcross.repository.UsuarioRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
@EnableScheduling
public class ImperiumcrossApplication {

    @Autowired
    private PasswordEncoder passwordEncoder;

    public static void main(String[] args) {
        SpringApplication.run(ImperiumcrossApplication.class, args);
    }

    @Bean
    public CommandLineRunner initialData(RolRepository rolRepository, UsuarioRepository usuarioRepository, PersonaRepository personaRepository) {

        return args -> {
            if (rolRepository.count() == 0) {

                Roles admin = new Roles();
                admin.setNombreRol("ADMINISTRADOR");

                Roles cliente = new Roles();
                cliente.setNombreRol("CLIENTE");

                Roles registrador = new Roles();
                registrador.setNombreRol("REGISTRADOR");

                rolRepository.save(admin);
                rolRepository.save(cliente);
                rolRepository.save(registrador);

                System.out.println("✔ Roles iniciales creados: ADMINISTRADOR, CLIENTE, REGISTRADOR");
            }

            // Crear usuarios de ejemplo, uno por cada rol
            if (usuarioRepository.count() == 0) {
                crearUsuarioEjemplo("admin@imperiumcross.com", "ADMINISTRADOR", "Juan", "Pérez", "García", "12345678", "DNI", rolRepository, usuarioRepository, personaRepository);
                crearUsuarioEjemplo("cliente@imperiumcross.com", "CLIENTE", "María", "López", "Martínez", "87654321", "DNI", rolRepository, usuarioRepository, personaRepository);
                crearUsuarioEjemplo("registrador@imperiumcross.com", "REGISTRADOR", "Carlos", "Rodríguez", "Sánchez", "11223344", "DNI", rolRepository, usuarioRepository, personaRepository);

                System.out.println("✔ Usuarios de ejemplo creados: uno por cada rol");
            }

            System.out.println("✔ Inicio correcto.");
        };
    }

    private void crearUsuarioEjemplo(String correo, String nombreRol, String nombre, String apellidoP, String apellidoM, String documento, String tipoDoc,
                                     RolRepository rolRepository, UsuarioRepository usuarioRepository, PersonaRepository personaRepository) {
        // Buscar el rol
        Roles rol = rolRepository.findByNombreRol(nombreRol).orElseThrow(() -> new RuntimeException("Rol no encontrado: " + nombreRol));

        // Crear persona
        Persona persona = new Persona();
        persona.setDocumento(documento);
        persona.setTipoDoc(tipoDoc);
        persona.setNombre(nombre);
        persona.setApellidoP(apellidoP);
        persona.setApellidoM(apellidoM);
        persona.setTelefono("999999999");
        persona.setFotoPerfil("default.jpg");

        Persona personaGuardada = personaRepository.save(persona);

        // Crear usuario
        Usuarios usuario = new Usuarios();
        usuario.setCorreo(correo);
        usuario.setContrasena(passwordEncoder.encode("password123")); // Contraseña por defecto
        usuario.setRol(rol);
        usuario.setPersona(personaGuardada);

        usuarioRepository.save(usuario);
    }
}
