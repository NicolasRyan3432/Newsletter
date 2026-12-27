package com.newsletter.observer;

import com.newsletter.domain.Publicacao;

/**
 * Define todos os comportamentos de um Assinante e define o método de atualização dos Assinantes
 */
public interface Assinante {
    void receberPublicacao(Publicacao publicacao);
    String getNome();
    String getContato();
}
