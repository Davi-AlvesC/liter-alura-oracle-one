package com.example.liter.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class LivroResponse {
    @JsonAlias("title")
    private String titulo;

    @JsonAlias("languages")
    private List<String> idiomas;

    @JsonAlias("download_count")
    private Integer numeroDownloads;

    @JsonAlias("authors")
    private List<AutorResponse> autores;

    public String getTitulo() { return titulo; }
    public List<String> getIdiomas() { return idiomas; }
    public Integer getNumeroDownloads() { return numeroDownloads; }
    public List<AutorResponse> getAutores() { return autores; }
}
