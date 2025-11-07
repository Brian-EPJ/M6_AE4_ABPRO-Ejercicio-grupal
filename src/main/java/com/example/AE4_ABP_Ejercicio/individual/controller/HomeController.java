package com.example.AE4_ABP_Ejercicio.individual.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

// Indica que esta clase es un controlador de Spring MVC.
// Se encarga de manejar las peticiones HTTP (GET, POST, etc.) y devolver vistas (HTML).
@Controller
public class HomeController {

    // Mapea la URL raíz "/" a este método.
    // Es decir, cuando el usuario entra a http://localhost:8080/
    @GetMapping("/")
    public String inicio(@AuthenticationPrincipal UserDetails user, Model model) {

        // Se inyecta automáticamente el usuario autenticado gracias a @AuthenticationPrincipal.
        // 'user' contendrá los datos del usuario logueado (username, roles, etc.).
        // Si nadie ha iniciado sesión, será null.

        // Agrega un atributo llamado "usuario" al modelo.
        // Si hay un usuario autenticado, mostrará su nombre de usuario;
        // si no, mostrará la palabra "invitado".
        model.addAttribute("usuario", user != null ? user.getUsername() : "invitado");

        // Retorna el nombre de la vista que se mostrará (index.html).
        // Spring buscará en: src/main/resources/templates/index.html
        return "index";
    }

    // Mapea la URL "/login" al método que devuelve la vista de login.
    // Esta página será mostrada cuando el usuario deba autenticarse.
    @GetMapping("/login")
    public String login() {
        // Retorna el nombre de la vista (login.html).
        return "login";
    }

    // Mapea la URL "/perfil" para mostrar el perfil del usuario autenticado.
    @GetMapping("/perfil")
    public String perfil(@AuthenticationPrincipal UserDetails user, Model model) {
        // Obtiene el usuario logueado y lo envía a la vista.
        // Aquí podrías también agregar más datos personalizados del perfil si los tuvieras.
        model.addAttribute("usuario", user.getUsername());

        // Retorna la vista (perfil.html).
        return "perfil";
    }
}

