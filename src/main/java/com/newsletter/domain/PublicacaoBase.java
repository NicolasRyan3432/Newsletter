package com.newsletter.domain;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public abstract class PublicacaoBase implements Publicacao {
    protected String titulo;
    protected String autor;
    protected LocalDate dataPublicacao;

    @Override
    public String renderizarConteudo() {
        return "Titulo: " + this.titulo + "\nAutor: " + this.autor +  "\nData: " + this.dataPublicacao;
    }

    @Override
    public String getAutor() { return this.autor; }

    @Override
    public String getTitulo() { return titulo; }

    @Override
    public LocalDate getDataPublicacao() { return dataPublicacao; }

    public String formatarData() {
        return this.dataPublicacao.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
    }

    public void setTitulo(String titulo) { this.titulo = titulo; }
    public void setAutor(String autor) { this.autor = autor; }
    public void setDataPublicacao(LocalDate dataPublicacao) { this.dataPublicacao = dataPublicacao; }
}
