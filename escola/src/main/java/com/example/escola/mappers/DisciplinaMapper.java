package com.example.escola.mappers;

import com.example.escola.dtos.DisciplinaRequest;
import com.example.escola.dtos.DisciplinaResponse;
import com.example.escola.entities.Disciplina;

;

public class DisciplinaMapper {
    
    public static Disciplina toEntity(DisciplinaRequest request) {
        Disciplina  disciplina= new Disciplina();
        disciplina.setName(request.name());
        return disciplina;
    }
    
    public static DisciplinaResponse toResponse(Disciplina disciplina) {
        return new DisciplinaResponse(
            disciplina.getId(),
            disciplina.getName()
        );
    }
}