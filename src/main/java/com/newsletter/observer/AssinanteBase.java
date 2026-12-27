package com.newsletter.observer;

import com.newsletter.domain.Publicacao;
import com.newsletter.util.Validacao;

import java.util.Objects;

/**
 * Classe assinante concreta, agrupa toda a validação para não ocorrer repetição nas outras classes Assinantes
 */
public abstract class AssinanteBase implements Assinante {
    private String nome;
    private final String contato;

    protected AssinanteBase(String nome, String contato) {
        this.nome = Validacao.validarTexto(nome, "Nome");
        this.contato = Validacao.validarTexto(contato, "Contato");
    }

    @Override
    public abstract void receberPublicacao(Publicacao publicacao);

    @Override
    public String getNome() { return this.nome; }
    @Override
    public String getContato() { return this.contato; }
    public void setNome(String nome) { this.nome = Validacao.validarTexto(nome, "Nome"); }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        AssinanteBase that = (AssinanteBase) o;
        // Contato serve como identificador único
        return Objects.equals(contato, that.contato);
    }

    @Override
    public int hashCode() {
        return Objects.hash(contato);
    }
}
