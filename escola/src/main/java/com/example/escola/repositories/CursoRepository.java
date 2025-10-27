package com.example.escola.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.escola.entities.Curso;


@Repository
public interface CursoRepository extends JpaRepository<Curso, Long> {
}