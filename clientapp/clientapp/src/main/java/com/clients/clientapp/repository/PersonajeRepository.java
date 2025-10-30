package com.clients.clientapp.repository;
import com.clients.clientapp.model.personajeValorantModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
@Repository

public interface PersonajeRepository extends JpaRepository<personajeValorantModel, Long> {

    personajeValorantModel findByNombre(String nombre);

    @Query("SELECT MAX(p.updatedAt) FROM personajeValorantModel p")
    LocalDateTime findLastUpdate();
}
