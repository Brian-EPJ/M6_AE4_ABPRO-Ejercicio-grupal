package com.example.AE4_ABP_Ejercicio.individual.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

// Indica que esta clase es un Controlador de Spring MVC.
// Un controlador maneja las peticiones HTTP y devuelve vistas (HTML) o respuestas.
@Controller
public class AdminController {

    // Esta anotación de seguridad verifica antes de ejecutar el método
    // si el usuario autenticado tiene el rol "ADMIN".
    // Si no lo tiene, Spring Security bloquea el acceso automáticamente (error 403).
    @PreAuthorize("hasRole('ADMIN')")

    // Define que este método responderá a solicitudes HTTP GET
    // dirigidas a la URL "/admin/panel".
    // Por ejemplo: http://localhost:8080/admin/panel
    @GetMapping("/admin/panel")

    // Método que maneja la petición GET.
    // Si el usuario tiene permiso, devuelve el nombre de la vista "admin/panel".
    // Spring buscará el archivo HTML correspondiente en:
    // src/main/resources/templates/admin/panel.html
    public String panelAdmin() {
        // Aquí podrías agregar lógica adicional, como cargar datos del panel.
        // Por ahora solo devuelve la vista del panel de administración.
        return "admin/panel";
    }
}
