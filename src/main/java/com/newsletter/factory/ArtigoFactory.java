package com.newsletter.factory;

import com.newsletter.domain.Artigo;
import com.newsletter.domain.Publicacao;

public class ArtigoFactory extends PublicacaoFactory {
    @Override
    public Artigo criarPublicacao(DadosPublicacao dados) {
        return new Artigo(dados.titulo(), dados.autor(), dados.dataPublicacao());
    }
}
