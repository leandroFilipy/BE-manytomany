package com.atividade.manytomany.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.atividade.manytomany.dto.CursoRequest;
import com.atividade.manytomany.dto.CursoResponse;
import com.atividade.manytomany.service.CursoService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/cursos")
@RequiredArgsConstructor
public class CursoController {
    
    private final CursoService service;


    @PostMapping
    public ResponseEntity<CursoResponse> create(@RequestBody CursoRequest cursoRequest){
        return ResponseEntity.status(201).body(service.create(cursoRequest));
    }

    @GetMapping("/{id}")
    public ResponseEntity<CursoResponse> listById(@PathVariable long id){
        return ResponseEntity.status(200).body(service.listById(id));
    }

    @GetMapping
    public ResponseEntity<List<CursoResponse>> listAll(){
        return ResponseEntity.status(200).body(service.listAll());
    }

}
