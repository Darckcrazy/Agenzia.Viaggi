package com.example.Agenzia.Viaggi.Payload;

import com.example.Agenzia.Viaggi.entities.StatoViaggio;

import java.time.LocalDate;

public class ViaggioDto {
    public Long id;
    public String destinazione;
    public LocalDate data;
    public StatoViaggio stato;
}
