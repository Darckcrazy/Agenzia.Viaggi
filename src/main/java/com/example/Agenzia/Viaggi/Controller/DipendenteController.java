package com.example.Agenzia.Viaggi.Controller;

import com.example.Agenzia.Viaggi.entities.Dipendente;
import com.example.Agenzia.Viaggi.Service.DipendenteService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/dipendenti")
public class DipendenteController {
    private final DipendenteService service;

    public DipendenteController(DipendenteService service) { this.service = service; }

    @GetMapping
    public Page<Dipendente> findAll(@RequestParam(defaultValue = "0") int page,
                                    @RequestParam(defaultValue = "10") int size,
                                    @RequestParam(defaultValue = "id") String sortBy) {
        return service.elenco(PageRequest.of(page, size, Sort.by(sortBy)));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Dipendente create(@RequestBody @Validated Dipendente payload, BindingResult validation) {
        if (validation.hasErrors()) throw new IllegalArgumentException(validation.getFieldErrors().get(0).getDefaultMessage());
        return service.crea(payload);
    }

    @GetMapping("/{id}")
    public Dipendente findById(@PathVariable Long id) { return service.dettaglio(id); }

    @PutMapping("/{id}")
    public Dipendente update(@PathVariable Long id, @RequestBody @Validated Dipendente payload, BindingResult validation) {
        if (validation.hasErrors()) throw new IllegalArgumentException(validation.getFieldErrors().get(0).getDefaultMessage());
        return service.aggiorna(id, payload);
    }

    @PatchMapping("/{id}/immagine")
    public Dipendente upload(@PathVariable Long id, @RequestParam("file") MultipartFile file) {
        return service.caricaImmagine(id, file);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { service.elimina(id); }
}
