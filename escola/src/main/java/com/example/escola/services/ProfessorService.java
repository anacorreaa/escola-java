package com.example.escola.services;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.escola.dtos.ProfessorRequest;
import com.example.escola.dtos.ProfessorResponse;
import com.example.escola.entities.Curso;
import com.example.escola.entities.Professor;
import com.example.escola.entities.Disciplina;
import com.example.escola.mappers.ProfessorMapper;
import com.example.escola.repositories.CursoRepository;
import com.example.escola.repositories.ProfessorRepository;
import com.example.escola.repositories.DisciplinaRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class ProfessorService {

    @Autowired
    private ProfessorRepository repository;
    
    @Autowired
    private CursoRepository cursoRepository;
    
    @Autowired
    private DisciplinaRepository disciplinaRepository;

    public List<ProfessorResponse> getProfessor() {
        return repository.findAll()
                .stream()
                .map(ProfessorMapper::toDTO)
                .toList();
    }

    public ProfessorResponse getProfessorById(long id) {
        return repository.findById(id)
                .map(ProfessorMapper::toDTO)
                .orElseThrow(() -> new EntityNotFoundException("Professor não cadastrado"));
    }

    public void deleteProfessorById(long id) {
        if (repository.existsById(id))
            repository.deleteById(id);
        else
            throw new EntityNotFoundException("Professor não existe");

    }

    public ProfessorResponse saveProfessor(ProfessorRequest request) {
        Professor professor = ProfessorMapper.toEntity(request);
        
        if (request.cursoId() != null) {
            Curso curso = cursoRepository.findById(request.cursoId())
                .orElseThrow(() -> new EntityNotFoundException("Curso não encontrado"));
            professor.setCurso(curso);
        }
        
        if (request.disciplinaIds() != null && !request.disciplinaIds().isEmpty()) {
            Set<Disciplina> disciplinas = new HashSet<>();
            for (Long disciplinaId : request.disciplinaIds()) {
                Disciplina disciplina = disciplinaRepository.findById(disciplinaId)
                    .orElseThrow(() -> new EntityNotFoundException("Disciplina não encontrada: " + disciplinaId));
                disciplinas.add(disciplina);
            }
            professor.setDisciplinas(disciplinas);
        }
        
        Professor savedProfessor = repository.save(professor);
        return ProfessorMapper.toDTO(savedProfessor);
    }

    public void updateProfessor(ProfessorRequest request, long id) {
        Professor professor = repository.findById(id)
            .orElseThrow(() -> new EntityNotFoundException("Professor não encontrado"));
        
        professor.setName(request.name());
        professor.setPrice(request.price());
        
        if (request.cursoId() != null) {
            Curso curso = cursoRepository.findById(request.cursoId())
                .orElseThrow(() -> new EntityNotFoundException("Curso não encontrado"));
            professor.setCurso(curso);
        } else {
            professor.setCurso(null);
        }
        
        if (request.disciplinaIds() != null) {
            Set<Disciplina> disciplinas = new HashSet<>();
            for (Long disciplinaId : request.disciplinaIds()) {
                Disciplina disciplina = disciplinaRepository.findById(disciplinaId)
                    .orElseThrow(() -> new EntityNotFoundException("Disciplina não encontrada: " + disciplinaId));
                disciplinas.add(disciplina);
            }
            professor.setDisciplinas(disciplinas);
        } else {
            professor.getDisciplinas().clear();
        }
        
        repository.save(professor);
    }

    public List<ProfessorResponse> getProfessorByCurso(long cursoId) {
        return repository.findByCursoId(cursoId)
                .stream()
                .map(ProfessorMapper::toDTO)
                .toList();
    }

}
