package com.atividade.manytomany.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.service.annotation.PutExchange;

import com.atividade.manytomany.dto.AlunoRequest;
import com.atividade.manytomany.dto.AlunoResponse;
import com.atividade.manytomany.service.AlunoService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/alunos")
@RequiredArgsConstructor
public class AlunoController {
    
    private final AlunoService alunoService;

    @PostMapping
    public ResponseEntity<AlunoResponse> create(@RequestBody AlunoRequest alunoRequest){
        return ResponseEntity.status(201).body(alunoService.create(alunoRequest));
    }

    @GetMapping("/{id}")
    public  ResponseEntity<AlunoResponse> listById (@PathVariable long id){
        return ResponseEntity.status(200).body(alunoService.findById(id));
    }

    @PutMapping("/{id}/matricular/{idCurso}")
    public ResponseEntity<AlunoResponse> matricular(@PathVariable long id, @PathVariable long idCurso){
        return ResponseEntity.status(201).body(alunoService.matricular(id, idCurso));
    }

}
