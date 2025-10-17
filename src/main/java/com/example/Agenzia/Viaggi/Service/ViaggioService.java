package com.example.Agenzia.Viaggi.Service;

import com.example.Agenzia.Viaggi.Excptions.NotFoundExeption;
import com.example.Agenzia.Viaggi.entities.StatoViaggio;
import com.example.Agenzia.Viaggi.entities.Viaggio;
import com.example.Agenzia.Viaggi.Repository.ViaggioRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class ViaggioService {
    private final ViaggioRepository repository;

    public ViaggioService(ViaggioRepository repository) {
        this.repository = repository;
    }

    public Page<Viaggio> elenco(Pageable pageable) { return repository.findAll(pageable); }

    public Viaggio crea(Viaggio v) { return repository.save(v); }

    public Viaggio dettaglio(Long id) {
        return repository.findById(id).orElseThrow(() -> new NotFoundExeption("Viaggio non trovato"));
    }

    public Viaggio aggiorna(Long id, Viaggio dati) {
        Viaggio v = dettaglio(id);
        v.setDestinazione(dati.getDestinazione());
        v.setData(dati.getData());
        v.setStato(dati.getStato());
        return repository.save(v);
    }

    public void elimina(Long id) { repository.deleteById(id); }

    public Viaggio cambiaStato(Long id, StatoViaggio stato) {
        Viaggio v = dettaglio(id);
        v.setStato(stato);
        return repository.save(v);
    }
}