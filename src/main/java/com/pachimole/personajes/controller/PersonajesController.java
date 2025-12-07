package com.pachimole.personajes.controller;

import com.pachimole.personajes.entity.Personaje;
import com.pachimole.personajes.service.PersonajesService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/personajes")
public class PersonajesController {

    public PersonajesController(PersonajesService personajesService) {
        this.personajesService = personajesService;
    }

    private final PersonajesService personajesService;

    @GetMapping ("/{id}")
    public ResponseEntity<?> buscarId(@PathVariable Long id){
        Personaje personajeBuscado= personajesService.buscarId(id);
        if(personajeBuscado !=null){
            return ResponseEntity.status(200).body(personajeBuscado);
        }else{return ResponseEntity.notFound().build();
        }
    }

    @GetMapping
    public ResponseEntity<?> listar(){
        List<Personaje> personajes= personajesService.listar();
        if(personajes.isEmpty()) return ResponseEntity.noContent().build();
        return ResponseEntity.ok(personajes);

    }

    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Personaje personaje){

        boolean personajeNuevo= personajesService.crear(personaje);
        if(personajeNuevo) return ResponseEntity.status(201).body(personaje);
        else return ResponseEntity.badRequest().build();

    }

    @DeleteMapping
    public ResponseEntity<?> eliminar(@RequestParam Long id){
        boolean elimina= personajesService.eliminar(id);
        if(elimina) return ResponseEntity.status(200).body("fue elminado.");
        else return ResponseEntity.status(404).body("No existe ese id. ");

    }




}