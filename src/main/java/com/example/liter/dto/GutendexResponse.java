package com.example.liter.service;

import java.net.http.*;
import java.net.URI;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.example.liter.dto.*;
import com.example.liter.model.*;

import org.springframework.stereotype.Service;

@Service
public class GutendexService {
    private final HttpClient client = HttpClient.newHttpClient();
    private final ObjectMapper mapper = new ObjectMapper();

    public Livro buscarLivroPorTitulo(String titulo) {
        try {
            String url = "https://gutendex.com/books/?search=" + titulo.replace(" ", "%20");

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .GET()
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            GutendexResponse gutendexResponse =
                    mapper.readValue(response.body(), GutendexResponse.class);

            if (gutendexResponse.getResults().isEmpty()) {
                return null;
            }

            LivroResponse lr = gutendexResponse.getResults().get(0);

            AutorResponse ar = lr.getAutores().isEmpty() ? null : lr.getAutores().get(0);

            Autor autor = new Autor();
            if (ar != null) {
                autor.setNome(ar.getNome());
                autor.setAnoNascimento(ar.getAnoNascimento());
                autor.setAnoFalecimento(ar.getAnoFalecimento());
            }

            Livro livro = new Livro();
            livro.setTitulo(lr.getTitulo());
            livro.setIdioma(lr.getIdiomas().isEmpty() ? "N/A" : lr.getIdiomas().get(0));
            livro.setNumeroDownloads(lr.getNumeroDownloads());
            livro.setAutor(autor);

            return livro;

        } catch (Exception e) {
            throw new RuntimeException("Erro ao consultar API: " + e.getMessage(), e);
        }
    }
}
