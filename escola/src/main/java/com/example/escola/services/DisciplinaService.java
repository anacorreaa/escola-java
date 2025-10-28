package com.example.escola.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.escola.dtos.DisciplinaRequest;
import com.example.escola.dtos.DisciplinaResponse;
import com.example.escola.entities.Disciplina;
import com.example.escola.mappers.DisciplinaMapper;
import com.example.escola.repositories.DisciplinaRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class DisciplinaService {
    
    @Autowired
    private DisciplinaRepository repository;
    
    public List<DisciplinaResponse> getAllDisciplinas() {
        return repository.findAll()
            .stream()
            .map(DisciplinaMapper::toResponse)
            .toList();
    }
    
    public DisciplinaResponse getDisciplinaById(Long id) {
        Disciplina disciplina = repository.findById(id)
            .orElseThrow(() -> new EntityNotFoundException("Disciplina não encontrada"));
        return DisciplinaMapper.toResponse(disciplina);
    }
    
    public DisciplinaResponse createDisciplina(DisciplinaRequest request) {
        Disciplina disciplina = DisciplinaMapper.toEntity(request);
        disciplina = repository.save(disciplina);
        return DisciplinaMapper.toResponse(disciplina);
    }
    
    public DisciplinaResponse updateDisciplina(Long id, DisciplinaRequest request) {
        Disciplina disciplina = repository.findById(id)
            .orElseThrow(() -> new EntityNotFoundException("Disciplina não encontrada"));
        disciplina.setName(request.name());
        disciplina = repository.save(disciplina);
        return DisciplinaMapper.toResponse(disciplina);
    }
    
    public void deleteDisciplina(Long id) {
        if (!repository.existsById(id)) {
            throw new EntityNotFoundException("Disciplina não encontrada");
        }
        repository.deleteById(id);
    }
}