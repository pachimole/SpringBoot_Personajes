package com.pachimole.personajes;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

//@RestController
@SpringBootApplication
public class PersonajesApplication {

    public static void main(String[] args) {
        SpringApplication.run(PersonajesApplication.class, args);
    }

//    @GetMapping
//    public String holaMundo(){
//        return "Hola Mundo";
//    }
}
