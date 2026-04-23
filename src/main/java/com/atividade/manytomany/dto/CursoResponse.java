package com.atividade.manytomany.dto;

import java.util.List;

import com.atividade.manytomany.model.Aluno;

public record CursoResponse(
    long id,
    String nome, 
    List<Aluno>alunos
) {
}
