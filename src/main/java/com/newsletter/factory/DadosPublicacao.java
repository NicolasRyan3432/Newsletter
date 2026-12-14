package com.newsletter.factory;

import com.newsletter.util.Validacao;
import java.time.LocalDate;

// Record que recebe os dados de uma publicação
public record DadosPublicacao(String titulo,
                              String autor,
                              String conteudo,
                              String patrocinador,
                              LocalDate dataPublicacao) {
    // Construtor para sanatizar erros de null ou de espaços vazios
    public DadosPublicacao {
        titulo = Validacao.validarTexto(titulo, "Título");
        autor = Validacao.validarTexto(autor, "Autor");
        Validacao.validarNaoNulo(dataPublicacao, "Data de Publicação");
        conteudo = (conteudo == null || conteudo.isBlank()) ? null : conteudo.strip();
        patrocinador = (patrocinador == null || patrocinador.isBlank()) ? null : patrocinador.strip();
    }


    public static DadosPublicacao paraSecao(String titulo, String autor, LocalDate dataPublicacao) {
        return new DadosPublicacao(titulo, autor, null, null, dataPublicacao);
    }

    public static DadosPublicacao paraArtigo(String titulo, String autor, String conteudo, LocalDate dataPublicacao) {
        return new DadosPublicacao(titulo, autor, conteudo, null, dataPublicacao);
    }
}