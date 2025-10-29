package com.example.app1;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AppController {

    @GetMapping("/app1")
    public String datos() {
        return "Nombre: Abel Mendez<br>" +
                "Matrícula: 03112133<br>" +
                "Escuela: Universidad TecMilenio<br>" +
                "Materia: Computacion avanzada en Java<br>" +
                "Profesor: José Alfredo Jiménez Hernández";}
}
