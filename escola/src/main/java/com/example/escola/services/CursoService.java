package com.example.escola.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.escola.dtos.CursoRequest;
import com.example.escola.dtos.CursoResponse;
import com.example.escola.dtos.ProfessorResponse;
import com.example.escola.entities.Curso;
import com.example.escola.mappers.CursoMapper;
import com.example.escola.mappers.ProfessorMapper;
import com.example.escola.repositories.CursoRepository;
import com.example.escola.repositories.ProfessorRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class CursoService {
    
    @Autowired
    private CursoRepository cursoRepository;

    @Autowired
    private ProfessorRepository professorRepository;

    
    public List<CursoResponse> getAllCursos() {
        return cursoRepository.findAll()
            .stream()
            .map(CursoMapper::toResponse)
            .toList();
    }
    
    public CursoResponse getCategoryById(Long id) {
        Curso curso = cursoRepository.findById(id)
            .orElseThrow(() -> new EntityNotFoundException("Curso não encontrado"));
        return CursoMapper.toResponse(curso);
    }
    
    public CursoResponse createCategory(CursoRequest request) {
        Curso curso = CursoMapper.toEntity(request);
        curso = cursoRepository.save(curso);
        return CursoMapper.toResponse(curso);
    }
    
    public CursoResponse updateCategory(Long id, CursoRequest request) {
        Curso curso = cursoRepository.findById(id)
            .orElseThrow(() -> new EntityNotFoundException("Curso não encontrado"));
        curso.setName(request.name());
        curso = cursoRepository.save(curso);
        return CursoMapper.toResponse(curso);
    }
    
    public void deleteCategory(Long id) {
        if (!cursoRepository.existsById(id)) {
            throw new EntityNotFoundException("Curso não encontrado");
        }
        cursoRepository.deleteById(id);
    }

    public List<ProfessorResponse> getProfessorFromCurso(long id) {
        return professorRepository.findByCursoId(id)
            .stream()
            .map(ProfessorMapper::toDTO)
            .toList();
    }
}