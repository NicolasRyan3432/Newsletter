package com.newsletter.factory;

import com.newsletter.domain.Artigo;

/**
 * Classe fábrica concreta, retorna um Artigo
 */
public class ArtigoFactory extends PublicacaoFactory<Artigo> {
    @Override
    protected Artigo instanciar(DadosPublicacao dados) {
        return new Artigo(dados.titulo(), dados.autor(), dados.conteudo(), dados.dataPublicacao());
    }
}
