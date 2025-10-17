package com.example.Agenzia.Viaggi.entities;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "viaggi")
public class Viaggio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String destinazione;
    private LocalDate data;

    @Enumerated(EnumType.STRING)
    private StatoViaggio stato = StatoViaggio.IN_PROGRAMMA;

    public long getId() {
        return id;
    }

    public String getDestinazione() {
        return destinazione;
    }

    public LocalDate getData() {
        return data;
    }

    public StatoViaggio getStato() {
        return stato;
    }

    public void setId(long id) {
        this.id = id;
    }

    public void setDestinazione(String destinazione) {
        this.destinazione = destinazione;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public void setStato(StatoViaggio stato) {
        this.stato = stato;
    }
}
