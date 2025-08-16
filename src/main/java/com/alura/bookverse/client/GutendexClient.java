package com.alura.bookverse.client;



import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Component
public class GutendexClient {

    private static final String BASE_URL = "https://gutendex.com/books/?search=";

    private final HttpClient http = HttpClient.newHttpClient();
    private final ObjectMapper mapper = new ObjectMapper();

    public Optional<GutendexBook> buscarPrimeiroPorTitulo(String titulo) {
        List<GutendexBook> lista = buscarTodosPorTitulo(titulo);
        return lista.stream().findFirst();
    }

    public List<GutendexBook> buscarTodosPorTitulo(String titulo) {
        try {
            String encoded = URLEncoder.encode(titulo, StandardCharsets.UTF_8);
            HttpRequest req = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL + encoded))
                    .GET()
                    .build();

            HttpResponse<String> resp = http.send(req, HttpResponse.BodyHandlers.ofString());
            if (resp.statusCode() != 200) return Collections.emptyList();

            GutendexResponse response = mapper.readValue(resp.body(), GutendexResponse.class);
            return response.results == null ? Collections.emptyList() : response.results;
        } catch (IOException | InterruptedException e) {
            return Collections.emptyList();
        }
    }

    /* =====================  DTOs do cliente  ===================== */

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class GutendexResponse {
        public List<GutendexBook> results;
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class GutendexBook {
        public int id;

        @JsonAlias("title")
        public String titulo;

        @JsonAlias("authors")
        public List<GutendexAuthor> autores;

        @JsonAlias("languages")
        public List<String> idiomas;

        @JsonAlias("download_count")
        public Integer downloads;
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class GutendexAuthor {
        @JsonAlias("name")
        public String nome;

        @JsonAlias("birth_year")
        public Integer nascimento;

        @JsonAlias("death_year")
        public Integer falecimento;
    }
}

