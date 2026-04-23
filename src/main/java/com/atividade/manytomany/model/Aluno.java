package com.atividade.manytomany.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Aluno {
    

    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String nome;

    @ManyToMany()
    @JsonBackReference
    @JsonIgnoreProperties("alunos") // <--- ISSO AQUI É A CHAVE
    private List <Curso> cursos;

    public Aluno(String nome) {
        this.nome = nome;
    }

    public Aluno(String nome, List cursos) {
        this.nome = nome;
        this.cursos = cursos;
    }
    

}
