package com.example.escola.controllers;

import java.net.URI;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.example.escola.dtos.DisciplinaRequest;
import com.example.escola.dtos.DisciplinaResponse;
import com.example.escola.services.DisciplinaService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/disciplina")
@CrossOrigin
public class DisciplinaController {
 
    @Autowired
    private DisciplinaService service;
    
    @GetMapping
    public ResponseEntity<List<DisciplinaResponse>> getAllDisciplinas() {
        List<DisciplinaResponse> disciplinas = service.getAllDisciplinas();
        return ResponseEntity.ok(disciplinas);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<DisciplinaResponse> getDisciplinaById(@PathVariable Long id) {
        DisciplinaResponse disciplina = service.getDisciplinaById(id);
        return ResponseEntity.ok(disciplina);
    }
    
    @PostMapping
    public ResponseEntity<DisciplinaResponse> createDisciplina(@Valid @RequestBody DisciplinaRequest request) {
        DisciplinaResponse disciplina = service.createDisciplina(request);
        URI location = ServletUriComponentsBuilder
            .fromCurrentRequest()
            .path("/{id}")
            .buildAndExpand(disciplina.id())
            .toUri();
        return ResponseEntity.created(location).body(disciplina);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<DisciplinaResponse> updateDisciplina(@PathVariable Long id, @Valid @RequestBody DisciplinaRequest request) {
        DisciplinaResponse disciplina = service.updateDisciplina(id, request);
        return ResponseEntity.ok(disciplina);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDisciplina(@PathVariable Long id) {
        service.deleteDisciplina(id);
        return ResponseEntity.noContent().build();
    }

}
