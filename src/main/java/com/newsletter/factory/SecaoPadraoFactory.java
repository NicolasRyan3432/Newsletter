package com.newsletter.factory;

import com.newsletter.composite.Secao;

/**
 * Classe fábrica concreta, retorna uma seção padrão contendo duas subseções
 */
public class SecaoPadraoFactory extends PublicacaoFactory<Secao> {
    @Override
    protected Secao instanciar(DadosPublicacao dados) {
        Secao secao = new Secao(dados.titulo(), dados.autor(), dados.dataPublicacao());
        secao.adicionarPublicacao(new Secao("Destaques", dados.autor(), dados.dataPublicacao()));
        secao.adicionarPublicacao(new Secao("Patrocinados", dados.autor(), dados.dataPublicacao()));
        return secao;
    }
}
