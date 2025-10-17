package com.example.Agenzia.Viaggi.Repository;


import com.example.Agenzia.Viaggi.entities.Dipendente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DipendenteRepository extends JpaRepository<Dipendente, Long> {
    Optional<Dipendente> findByUsername(String username);
    boolean existsByUsername(String username);
}