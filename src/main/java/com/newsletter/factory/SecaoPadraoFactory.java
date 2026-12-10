package com.newsletter.factory;

import com.newsletter.composite.Secao;

// Retorna uma Secao padrao contendo a secao destaques e patrocinados
public class SecaoPadraoFactory extends PublicacaoFactory {
    @Override
    public Secao criarPublicacao(DadosPublicacao dados) {
        Secao secao = new Secao(dados.titulo(), dados.autor(), dados.dataPublicacao());
        secao.adicionarPublicacao(new Secao("Destaques", dados.autor(), dados.dataPublicacao()));
        secao.adicionarPublicacao(new Secao("Patrocinados", dados.autor(), dados.dataPublicacao()));
        return secao;
    }
}
