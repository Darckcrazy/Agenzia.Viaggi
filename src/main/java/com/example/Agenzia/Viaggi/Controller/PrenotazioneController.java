package com.example.Agenzia.Viaggi.Controller;

import com.example.Agenzia.Viaggi.Payload.PrenotazioneDto;
import com.example.Agenzia.Viaggi.entities.Prenotazione;
import com.example.Agenzia.Viaggi.Service.PrenotazioneService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/prenotazioni")
public class PrenotazioneController {
    private final PrenotazioneService service;

    public PrenotazioneController(PrenotazioneService service) { this.service = service; }

    @GetMapping
    public Page<Prenotazione> findAll(@RequestParam(defaultValue = "0") int page,
                                      @RequestParam(defaultValue = "10") int size,
                                      @RequestParam(defaultValue = "id") String sortBy) {
        return service.elenco(PageRequest.of(page, size, Sort.by(sortBy)));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Prenotazione create(@RequestBody @Validated PrenotazioneDto payload, BindingResult validation) {
        if (validation.hasErrors()) throw new IllegalArgumentException(validation.getFieldErrors().get(0).getDefaultMessage());
        return service.crea(payload.viaggioId, payload.dipendenteId, payload.dataRichiesta, payload.note, payload.preferenze);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { service.elimina(id); }
}