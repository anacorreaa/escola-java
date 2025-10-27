package com.example.escola.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.escola.entities.Professor;



public interface ProfessorRepository extends JpaRepository<Professor,Long>{
    
    List<Professor> findByCursoId(Long cursoId);
    
}
