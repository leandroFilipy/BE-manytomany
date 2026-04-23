package com.atividade.manytomany.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.atividade.manytomany.dto.CursoRequest;
import com.atividade.manytomany.dto.CursoResponse;
import com.atividade.manytomany.mapper.CursoMapper;
import com.atividade.manytomany.model.Curso;
import com.atividade.manytomany.repository.CursoRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CursoService {
    
    private final CursoRepository repository;
    private final CursoMapper mapper;


    public CursoResponse create(CursoRequest cursoRequest){
        Curso curso = mapper.toEntity(cursoRequest);
        Curso curso2 = repository.save(curso); 
        CursoResponse cursoResponse = mapper.toResponse(curso2);

        return cursoResponse;
    }

    public CursoResponse listById(long id){
        Curso curso = repository.findById(id).orElseThrow(() -> new RuntimeException());
        CursoResponse cursoResponse = mapper.toResponse(curso);
        return cursoResponse;
    }

    public List<CursoResponse> listAll(){
        List<Curso> cursos = repository.findAll();
        List<CursoResponse> dto = new ArrayList<>();

        for(Curso c: cursos){
            dto.add(mapper.toResponse(c));
        }
        return dto;
    }

}
