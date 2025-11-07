package com.example.AE4_ABP_Ejercicio.individual.service;

import com.example.AE4_ABP_Ejercicio.individual.modelo.Usuario;
import com.example.AE4_ABP_Ejercicio.individual.repository.UsuarioRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService implements UserDetailsService {

    private final UsuarioRepository usuarioRepository;

    // Inyección de dependencias del repositorio
    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    /**
     * Método utilizado por Spring Security para autenticar a un usuario.
     * Se ejecuta automáticamente cuando alguien intenta iniciar sesión.
     *
     * @param username nombre de usuario recibido desde el formulario de login
     * @return un objeto UserDetails con la información del usuario
     * @throws UsernameNotFoundException si no se encuentra el usuario en la base de datos
     */
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        // 1️⃣ Buscar el usuario en la base de datos usando el repositorio
        Usuario u = usuarioRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado: " + username));

        // 2️⃣ Crear la lista de autoridades (roles o permisos)
        //    Spring espera que los roles empiecen con "ROLE_"
        //    Ejemplo: si u.getRole() = "ADMIN" → se genera "ROLE_ADMIN"
        var authorities = List.of(new SimpleGrantedAuthority("ROLE_" + u.getRole()));

        // 3️⃣ Devolver un objeto UserDetails (clase de Spring Security)
        //    Aquí indicamos:
        //    - username: el nombre de usuario
        //    - password: la contraseña encriptada (debe estar codificada con BCrypt)
        //    - enabled: si el usuario está habilitado
        //    - accountNonExpired: true → cuenta no expirada
        //    - credentialsNonExpired: true → credenciales válidas
        //    - accountNonLocked: true → no está bloqueado
        //    - authorities: lista de roles o permisos
        return new org.springframework.security.core.userdetails.User(
                u.getUsername(),
                u.getPassword(),
                u.isEnabled(),
                true,
                true,
                true,
                authorities
        );
    }
}

