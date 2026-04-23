package com.atividade.manytomany.mapper;

import org.springframework.stereotype.Component;

import com.atividade.manytomany.dto.CursoRequest;
import com.atividade.manytomany.dto.CursoResponse;
import com.atividade.manytomany.model.Curso;

import jakarta.persistence.Entity;

@Component
public class CursoMapper {
    
    public Curso toEntity (CursoRequest cursoRequest){
        return new Curso(
            cursoRequest.nome()
        );
    }

    public CursoResponse toResponse(Curso curso){
        return new CursoResponse(
            curso.getId(),
            curso.getNome(),
            curso.getAlunos()
        );
    }
}
