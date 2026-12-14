package com.newsletter.factory;

import com.newsletter.domain.Publicacao;

/**
 * Define o método genérico factory instanciar e o método template criarPublicacao
 * @param <T>
 */
public abstract class PublicacaoFactory<T extends Publicacao> {

    /**
     * Muda assinatura de criarPublicacao(String titulo, String autor, LocalDate dataPublicacao);
     * para usar o record DadosPublicacao.
     * Usa Generics para que as classes que a implementem define o tipo de retorno e
     * Template method criarPublicacao para poder sanatizar os dados
     * (bloqueia nulo em DadosPublicacao e garante que não veio nulo no método fábrica)
     * @param dados record com as informações da Publicação
     * @return {@code <T>} -> tipo genérico
     */
    public final T criarPublicacao(DadosPublicacao dados) {
        if(dados == null) throw new IllegalArgumentException("Erro: dados da publicação estão vazios!!!");
        return instanciar(dados);
    }

    /**
     * Novo método fábrica
     * @param dados record com as informações da Publicação
     * @return {@code <T>} -> tipo genérico
     */
    protected abstract T instanciar(DadosPublicacao dados);
}
