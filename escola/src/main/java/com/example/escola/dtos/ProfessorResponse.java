package com.example.escola.dtos;

import java.util.Set;

public record ProfessorResponse(
        Long id,
        String name,
        Double price,
        CursoResponse curso,
        Set<DisciplinaResponse> disciplina
) {}
