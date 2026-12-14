package com.newsletter.domain;

import java.time.LocalDate;

public class Artigo extends PublicacaoBase {
    public Artigo() {
        this.titulo = "Artigo Genérico";
        this.autor = "Autor Genérico";
        this.conteudo = "Conteúdo Genérico";
        this.dataPublicacao = LocalDate.now();
    }

    public Artigo(String titulo, String autor, String conteudo, LocalDate dataPublicacao)  {
        this.titulo = titulo;
        this.autor = autor;
        this.conteudo = conteudo;
        this.dataPublicacao = dataPublicacao;
    }

    @Override
    public String renderizarConteudo() {
        return """
                Título do Artigo: %s
                Autor do Artigo: %s
                Data do Artigo: %s
                Conteúdo do Artigo:
                %s
                """.formatted(titulo, autor, formatarData(), conteudo);
    }
}
