package com.example.Agenzia.Viaggi.Service;

import com.example.Agenzia.Viaggi.Excptions.ValidationExeption;
import com.example.Agenzia.Viaggi.entities.Dipendente;
import com.example.Agenzia.Viaggi.entities.Viaggio;
import com.example.Agenzia.Viaggi.entities.Prenotazione;
import com.example.Agenzia.Viaggi.Repository.PrenotazioneRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class PrenotazioneService {
    private final PrenotazioneRepository repository;
    private final ViaggioService viaggioService;
    private final DipendenteService dipendenteService;

    public PrenotazioneService(PrenotazioneRepository repository, ViaggioService viaggioService, DipendenteService dipendenteService) {
        this.repository = repository;
        this.viaggioService = viaggioService;
        this.dipendenteService = dipendenteService;
    }

    public Page<Prenotazione> elenco(Pageable pageable) { return repository.findAll(pageable); }

    public Prenotazione crea(Long viaggioId, Long dipendenteId, LocalDate data, String note, String preferenze) {
        Viaggio v = viaggioService.dettaglio(viaggioId);
        Dipendente d = dipendenteService.dettaglio(dipendenteId);

        // regola: un dipendente non può avere più prenotazioni nello stesso giorno
        if (repository.existsByDipendenteIdAndDataRichiesta(d.getId(), data)) {
            throw new ValidationExeption("Il dipendente ha già una prenotazione per il " + data);
        }

        Prenotazione p = new Prenotazione();
        p.setViaggio(v);
        p.setDipendente(d);
        p.setDataRichiesta(data);
        p.setNote(note);
        p.setPreferenze(preferenze);
        return repository.save(p);
    }

    public void elimina(Long id) { repository.deleteById(id); }
}
