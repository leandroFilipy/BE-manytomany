package com.atividade.manytomany.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.atividade.manytomany.dto.AlunoRequest;
import com.atividade.manytomany.dto.AlunoResponse;
import com.atividade.manytomany.mapper.AlunoMapper;
import com.atividade.manytomany.model.Aluno;
import com.atividade.manytomany.model.Curso;
import com.atividade.manytomany.repository.AlunoRepository;
import com.atividade.manytomany.repository.CursoRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AlunoService {

    private final AlunoRepository repository;
    private final CursoRepository repository2;
    private final AlunoMapper mapper;


    public AlunoResponse create(AlunoRequest alunoRequest){

        Aluno aluno = mapper.toEntity(alunoRequest);
        Aluno aluno2 = repository.save(aluno);
        AlunoResponse alunoResponse = mapper.toResponse(aluno2);
        return alunoResponse;
    }

    public List<AlunoResponse> listAll(long id){
        
        List<Aluno> alunos = repository.findAll();
        List<AlunoResponse> alunoResponse = new ArrayList<>();

        for(Aluno a: alunos){
            alunoResponse.add(mapper.toResponse(a));
        }
        return alunoResponse;
    }

    public AlunoResponse findById(long id){
        Aluno aluno = repository.findById(id).orElseThrow(() -> new RuntimeException(""));
        AlunoResponse alunoResponse = mapper.toResponse(aluno);

        return alunoResponse;
    }

    @Transactional
    public AlunoResponse matricular(long idAluno, long idCurso){

        Aluno aluno = repository.findById(idAluno).orElseThrow(() -> new RuntimeException(""));
        Curso curso = repository2.findById(idCurso).orElseThrow(() -> new RuntimeException(""));

        if (!aluno.getCursos().contains(curso)) {
            aluno.getCursos().add(curso);
        }
        aluno.getCursos().add(curso);
        AlunoResponse alunoResponse = mapper.toResponse(aluno);
        return alunoResponse;
    }

    
}
