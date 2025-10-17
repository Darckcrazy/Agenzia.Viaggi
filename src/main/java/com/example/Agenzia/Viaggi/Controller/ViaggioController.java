package com.example.Agenzia.Viaggi.Controller;

import com.example.Agenzia.Viaggi.entities.StatoViaggio;
import com.example.Agenzia.Viaggi.entities.Viaggio;
import com.example.Agenzia.Viaggi.Service.ViaggioService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/viaggi")
public class ViaggioController {
    private final ViaggioService service;

    public ViaggioController(ViaggioService service) { this.service = service; }

    @GetMapping
    public Page<Viaggio> findAll(@RequestParam(defaultValue = "0") int page,
                                 @RequestParam(defaultValue = "10") int size,
                                 @RequestParam(defaultValue = "data") String sortBy) {
        return service.elenco(PageRequest.of(page, size, Sort.by(sortBy)));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Viaggio create(@RequestBody @Validated Viaggio payload, BindingResult validation) {
        if (validation.hasErrors()) throw new IllegalArgumentException(validation.getFieldErrors().get(0).getDefaultMessage());
        if (payload.getStato() == null) payload.setStato(StatoViaggio.IN_PROGRAMMA);
        return service.crea(payload);
    }

    @GetMapping("/{id}")
    public Viaggio findById(@PathVariable Long id) { return service.dettaglio(id); }

    @PutMapping("/{id}")
    public Viaggio update(@PathVariable Long id, @RequestBody @Validated Viaggio payload, BindingResult validation) {
        if (validation.hasErrors()) throw new IllegalArgumentException(validation.getFieldErrors().get(0).getDefaultMessage());
        return service.aggiorna(id, payload);
    }

    @PatchMapping("/{id}/stato")
    public Viaggio changeState(@PathVariable Long id, @RequestParam StatoViaggio stato) {
        return service.cambiaStato(id, stato);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { service.elimina(id); }
}