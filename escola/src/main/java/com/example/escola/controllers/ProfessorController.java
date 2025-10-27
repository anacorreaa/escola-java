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

import com.example.escola.dtos.ProfessorRequest;
import com.example.escola.dtos.ProfessorResponse;
import com.example.escola.services.ProfessorService;

import jakarta.validation.Valid;



@RestController
@RequestMapping("professor")
@CrossOrigin
public class ProfessorController {
@Autowired
    private ProfessorService service;

    @GetMapping
    public ResponseEntity<List<ProfessorResponse>> getProfessor() {
        return ResponseEntity.ok(service.getProfessor());
    }

    @GetMapping("{id}")
    public ResponseEntity<ProfessorResponse> getProfessorById(@PathVariable long id) {
        return ResponseEntity.ok(service.getProfessorById(id));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteProfessorById(@PathVariable long id)
    {
        service.deleteProfessorById(id);
        return ResponseEntity.noContent().build();
    }


   @PostMapping
    public ResponseEntity<ProfessorResponse> saveProfessor(@Valid @RequestBody ProfessorRequest request)
    {
        ProfessorResponse response = service.saveProfessor(request);
        
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(response.id())
                .toUri();

        return ResponseEntity.created(location)
                             .body(response);
    }


    @PutMapping("{id}")
    public ResponseEntity<Void> updateProfessor( @PathVariable long id,
                                               @Valid @RequestBody ProfessorRequest request
                                              )
    {
        service.updateProfessor(request, id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("curso/{cursoId}")
    public ResponseEntity<List<ProfessorResponse>> getProfessorByCurso(@PathVariable long cursoId) {
        return ResponseEntity.ok(service.getProfessorByCurso(cursoId));
    }

}
    

