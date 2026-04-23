package com.atividade.manytomany.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.atividade.manytomany.model.Aluno;

@Repository
public interface AlunoRepository extends JpaRepository <Aluno, Long>{

    
}
