package com.newsletter.factory;

import java.time.LocalDate;

// Record que recebe os dados de uma publicação
public record DadosPublicacao(String titulo,
                              String autor,
                              LocalDate dataPublicacao,
                              String patrocinador) {

    // méttodo fábrica estática para retornar o DadosPublicacao quando não tiver patrocinador (quando não for ArtigoPublicitario)
    public static DadosPublicacao basico(String titulo, String autor, LocalDate dataPublicacao) {
        return new DadosPublicacao(titulo, autor, dataPublicacao, null);
    }
}