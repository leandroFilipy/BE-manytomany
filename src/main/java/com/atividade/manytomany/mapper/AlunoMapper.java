package com.atividade.manytomany.mapper;

import org.springframework.stereotype.Component;

import com.atividade.manytomany.dto.AlunoRequest;
import com.atividade.manytomany.dto.AlunoResponse;
import com.atividade.manytomany.model.Aluno;

@Component
public class AlunoMapper {

    public Aluno toEntity(AlunoRequest alunoRequest){
        return new Aluno(
            alunoRequest.nome()
        );
    }

    public AlunoResponse toResponse(Aluno aluno){
        return new AlunoResponse(
            aluno.getId(),
            aluno.getNome(),
            aluno.getCursos()
        );
    }
    
}
