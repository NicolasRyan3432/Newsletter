package com.newsletter.factory;

import com.newsletter.domain.Publicacao;

public abstract class PublicacaoFactory {
    // muda assinatura de criarPublicacao(String titulo, String autor, LocalDate dataPublicacao);
    // para usar o record DadosPublicacao.
    public abstract Publicacao criarPublicacao(DadosPublicacao dados);
}
