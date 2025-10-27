package com.example.escola.mappers;

import java.util.stream.Collectors;

import com.example.escola.dtos.ProfessorRequest;
import com.example.escola.dtos.ProfessorResponse;
import com.example.escola.entities.Professor;


public class ProfessorMapper {

    public static Professor toEntity(ProfessorRequest request) {
        Professor p = new Professor();
        p.setName(request.name());
        p.setPrice(request.price());
        return p;
    }

    public static ProfessorResponse toDTO(Professor professor) {
        return new ProfessorResponse(
            professor.getId(),
            professor.getName(),
            professor.getPrice(),
            professor.getCurso() != null ? CursoMapper.toResponse(professor.getCurso()) : null,
            professor.getDisciplinas().stream()
                .map(DisciplinaMapper::toResponse)
                .collect(Collectors.toSet())
        );
    }
}
