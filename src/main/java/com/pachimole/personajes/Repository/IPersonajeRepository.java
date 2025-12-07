package com.pachimole.personajes.Repository;

import com.pachimole.personajes.entity.Personaje;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IPersonajeRepository extends JpaRepository<Personaje, Long> {
}