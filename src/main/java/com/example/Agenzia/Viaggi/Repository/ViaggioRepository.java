package com.example.Agenzia.Viaggi.Repository;

import com.example.Agenzia.Viaggi.entities.Viaggio;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ViaggioRepository extends JpaRepository<Viaggio, Long> { }