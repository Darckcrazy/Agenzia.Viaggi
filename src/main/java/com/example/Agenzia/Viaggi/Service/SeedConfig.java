package com.example.Agenzia.Viaggi.Service;

import com.example.Agenzia.Viaggi.entities.*;
import com.example.Agenzia.Viaggi.Repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;

@Configuration
public class SeedConfig {
    @Bean
    CommandLineRunner seed(ViaggioRepository viaggi, DipendenteRepository dipendenti, PrenotazioneRepository prenotazioni) {
        return args -> {
            if (dipendenti.count() == 0) {
                Dipendente d1 = new Dipendente();
                d1.setUsername("mrossi"); d1.setNome("Mario"); d1.setCognome("Rossi"); d1.setEmail("mario.rossi@azienda.it");
                d1 = dipendenti.save(d1);

                Dipendente d2 = new Dipendente();
                d2.setUsername("lbianchi"); d2.setNome("Luca"); d2.setCognome("Bianchi"); d2.setEmail("luca.bianchi@azienda.it");
                d2 = dipendenti.save(d2);

                Viaggio v1 = new Viaggio();
                v1.setDestinazione("Berlino"); v1.setData(LocalDate.parse("2025-12-01")); v1.setStato(StatoViaggio.IN_PROGRAMMA);
                v1 = viaggi.save(v1);

                Viaggio v2 = new Viaggio();
                v2.setDestinazione("Madrid"); v2.setData(LocalDate.parse("2025-12-10")); v2.setStato(StatoViaggio.IN_PROGRAMMA);
                v2 = viaggi.save(v2);

                Prenotazione p1 = new Prenotazione();
                p1.setViaggio(v1); p1.setDipendente(d1); p1.setDataRichiesta(LocalDate.parse("2025-11-01"));
                p1.setNote("Posto corridoio"); p1.setPreferenze("Volo LH");
                prenotazioni.save(p1);

                Prenotazione p2 = new Prenotazione();
                p2.setViaggio(v2); p2.setDipendente(d2); p2.setDataRichiesta(LocalDate.parse("2025-11-02"));
                p2.setNote("Vicina uscita"); p2.setPreferenze("Hotel centrale");
                prenotazioni.save(p2);
            }
        };
    }
}