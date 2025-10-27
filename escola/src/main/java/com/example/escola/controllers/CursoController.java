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

import com.example.escola.dtos.CursoRequest;
import com.example.escola.dtos.CursoResponse;
import com.example.escola.dtos.ProfessorResponse;
import com.example.escola.services.CursoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/cursos")
@CrossOrigin
public class CursoController {
    @Autowired
    private CursoService cursoService;


    
    @GetMapping
    public ResponseEntity<List<CursoResponse>> getAllCategories() {
        List<CursoResponse> cursos = cursoService.getAllCursos();
        return ResponseEntity.ok(cursos);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<CursoResponse> getCursoById(@PathVariable Long id) {
        CursoResponse curso = cursoService.getCursoById(id);
        return ResponseEntity.ok(curso);
    }
    
    @PostMapping
    public ResponseEntity<CursoResponse> createCurso(@Valid @RequestBody CursoRequest request) {
        CursoResponse curso = cursoService.createCurso(request);
        URI location = ServletUriComponentsBuilder
            .fromCurrentRequest()
            .path("/{id}")
            .buildAndExpand(curso.id())
            .toUri();
        return ResponseEntity.created(location).body(curso);
    }
    
    @GetMapping("{cursoId}/professor")
    public ResponseEntity<List<ProfessorResponse>> getProfessorByCurso(@PathVariable long cursoId) {
        return ResponseEntity.ok(cursoService.getProfessorFromCurso(cursoId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CursoResponse> updateCurso(@PathVariable Long id, @Valid @RequestBody CursoRequest request) {
        CursoResponse curso = cursoService.updateCurso(id, request);
        return ResponseEntity.ok(curso);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCurso(@PathVariable Long id) {
        cursoService.deleteCurso(id);
        return ResponseEntity.noContent().build();
    }

}
