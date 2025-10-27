package com.example.escola.mappers;

import com.example.escola.dtos.CursoRequest;
import com.example.escola.dtos.CursoResponse;
import com.example.escola.entities.Curso;

public class CursoMapper {
    
    public static Curso toEntity(CursoRequest request) {
        Curso curso = new Curso();
        curso.setName(request.name());
        return curso;
    }
    
    public static CursoResponse toResponse(Curso curso) {
        return new CursoResponse(
            curso.getId(),
            curso.getName()
        );
    }
}