package com.example.Agenzia.Viaggi.Service;

import com.example.Agenzia.Viaggi.Excptions.NotFoundExeption;
import com.example.Agenzia.Viaggi.Excptions.ValidationExeption;
import com.example.Agenzia.Viaggi.entities.Dipendente;
import com.example.Agenzia.Viaggi.Repository.DipendenteRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

@Service
public class DipendenteService {
    private final DipendenteRepository repository;

    @Value("${app.upload.dir}")
    private String uploadDir;

    public DipendenteService(DipendenteRepository repository) {
        this.repository = repository;
    }

    public Page<Dipendente> elenco(Pageable pageable) { return repository.findAll(pageable); }

    public Dipendente crea(Dipendente d) {
        if (repository.existsByUsername(d.getUsername())) {
            throw new ValidationExeption("Username già esistente");
        }
        return repository.save(d);
    }

    public Dipendente dettaglio(Long id) {
        return repository.findById(id).orElseThrow(() -> new NotFoundExeption("Dipendente non trovato"));
    }

    public Dipendente aggiorna(Long id, Dipendente dati) {
        Dipendente d = dettaglio(id);
        if (!d.getUsername().equals(dati.getUsername()) && repository.existsByUsername(dati.getUsername())) {
            throw new ValidationExeption("Username già esistente");
        }
        d.setUsername(dati.getUsername());
        d.setNome(dati.getNome());
        d.setCognome(dati.getCognome());
        d.setEmail(dati.getEmail());
        return repository.save(d);
    }

    public void elimina(Long id) { repository.deleteById(id); }

    public Dipendente caricaImmagine(Long id, MultipartFile file) {
        Dipendente d = dettaglio(id);
        if (file == null || file.isEmpty()) throw new ValidationExeption("File mancante");
        String filename = System.currentTimeMillis() + "_" + StringUtils.cleanPath(file.getOriginalFilename());
        try {
            Path dir = Path.of(uploadDir);
            Files.createDirectories(dir);
            Path dest = dir.resolve(filename);
            Files.copy(file.getInputStream(), dest, StandardCopyOption.REPLACE_EXISTING);
            return repository.save(d);
        } catch (IOException e) {
            throw new ValidationExeption("Impossibile salvare il file: " + e.getMessage());
        }
    }
}
