package org.example.Entities;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class BootCamp {

    private String nome;
    private String descricao;
    private final LocalDate datInicio = LocalDate.now();
    private LocalDate dataFinal = LocalDate.now().plusDays(45);
    private Set<Conteudo> conteudoList = new HashSet<>();
    private Set<Dev> devInscritos = new LinkedHashSet<>();


    public BootCamp() {
    }

    public BootCamp(String nome, String descricao, LocalDate dataFinal, Set<Conteudo> conteudoList, Set<Dev> devInscritos) {
        this.nome = nome;
        this.descricao = descricao;
        this.dataFinal = dataFinal;
        this.conteudoList = conteudoList;
        this.devInscritos = devInscritos;
    }


    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public LocalDate getDatInicio() {
        return datInicio;
    }

    public LocalDate getDataFinal() {
        return dataFinal;
    }

    public void setDataFinal(LocalDate dataFinal) {
        this.dataFinal = dataFinal;
    }

    public Set<Conteudo> getConteudoList() {
        return conteudoList;
    }

    public void setConteudoList(Set<Conteudo> conteudoList) {
        this.conteudoList = conteudoList;
    }

    public Set<Dev> getDevInscritos() {
        return devInscritos;
    }

    public void setDevInscritos(Set<Dev> devInscritos) {
        this.devInscritos = devInscritos;
    }
}

