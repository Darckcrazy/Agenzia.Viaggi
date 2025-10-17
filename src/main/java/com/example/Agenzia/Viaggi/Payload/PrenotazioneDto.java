package com.example.Agenzia.Viaggi.Payload;

import java.time.LocalDate;

public class PrenotazioneDto {
    public Long id;
    public Long viaggioId;
    public Long dipendenteId;
    public LocalDate dataRichiesta;
    public String note;
    public String preferenze;
}