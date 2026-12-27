package com.newsletter.domain;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public abstract class PublicacaoBase implements Publicacao {
    protected String titulo;
    protected String autor;
    protected String conteudo;
    protected LocalDate dataPublicacao;
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    @Override
    public String renderizarConteudo() {
        return """
                Titulo: %s
                Autor: %s
                Data: %s
                Conteúdo:
                %s
                """.formatted(titulo, autor, formatarData(), conteudo);
    }

    @Override
    public String getAutor() { return this.autor; }

    @Override
    public String getTitulo() { return titulo; }

    @Override
    public LocalDate getDataPublicacao() { return dataPublicacao; }

    // conteúdo da matéria
    public String getConteudo() { return conteudo; }

    public void setTitulo(String titulo) { this.titulo = titulo; }
    public void setAutor(String autor) { this.autor = autor; }
    public void setDataPublicacao(LocalDate dataPublicacao) { this.dataPublicacao = dataPublicacao; }
}
