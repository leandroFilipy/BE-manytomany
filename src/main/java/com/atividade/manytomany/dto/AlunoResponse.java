package com.atividade.manytomany.dto;

import java.util.List;

import com.atividade.manytomany.model.Curso;

public record AlunoResponse(
    long id,
    String nome,
    List<Curso>cursos
) {
}
