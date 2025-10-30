package com.clients.clientapp.model;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data

@Table(name = "personajes")

public class personajeValorantModel {

    // 🔹 Clave primaria
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 🔹 Campos principales
    @Column(length = 30, nullable = false)
    private String nombre;

    @Column(length = 50, nullable = false)
    private String ability1;

    @Column(length = 50, nullable = false)
    private String ability2;

    @Column(length = 255)
    private String description;

    // 🔹 Campos automáticos de fecha
    @CreationTimestamp
    @Column(updatable = false, name = "created_at")
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}
