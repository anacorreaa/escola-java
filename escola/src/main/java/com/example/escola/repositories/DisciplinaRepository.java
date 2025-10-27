package com.example.escola.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.escola.entities.Disciplina;



@Repository
public interface DisciplinaRepository extends JpaRepository<Disciplina, Long> {
}