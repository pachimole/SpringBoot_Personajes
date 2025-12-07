package com.pachimole.personajes.service;
import com.pachimole.personajes.Repository.IPersonajeRepository;
import com.pachimole.personajes.entity.Personaje;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
@Service

public class PersonajesService {
    private Personaje personaje1= new Personaje(1L,"AAtrox","Top");
    private Personaje personaje2= new Personaje(2L,"Jinx","Adc");
    private Personaje personaje3= new Personaje(3L,"Fiddlesticks","Jg");
    private List<Personaje> personajes= new ArrayList<>();

    private final IPersonajeRepository iPersonajeRepository;


    public PersonajesService(IPersonajeRepository iPersonajeRepository) {
        this.iPersonajeRepository = iPersonajeRepository;
    }
    public Personaje buscarId(Long id){

        Personaje personajeBuscamos=null;

        for (Personaje personaje : personajes) {
            if(personaje.getId().equals(id)){
                personajeBuscamos=personaje;
            }
        }
        return personajeBuscamos;

    }

    public List<Personaje> listar(){
        personajes.addAll(Arrays.asList(personaje1,personaje2));
        return personajes;
    }

    public boolean crear (Personaje personaje){
        personajes.add(personaje);
        return true;
    }


    public boolean eliminar(Long id){
        return personajes.removeIf(personaje -> personaje.getId().equals(id));
    }

    public Personaje getPersonaje3() {
        return personaje3;
    }

    public void setPersonaje3(Personaje personaje3) {
        this.personaje3 = personaje3;
    }
}
