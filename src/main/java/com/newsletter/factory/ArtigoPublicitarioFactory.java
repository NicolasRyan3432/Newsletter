package com.newsletter.factory;

import com.newsletter.domain.ArtigoPublicitario;
import com.newsletter.exception.NewsletterException;

public class ArtigoPublicitarioFactory extends PublicacaoFactory {
    // [REMOVIDO] Passa patrocinador no construtor do ArtigoPublicitarioFactory para o ArtigoPublicitario__.
    // Patrocinador agora vem do record DadosPublicacao para manter a factory *Stateless*

    @Override
    public ArtigoPublicitario criarPublicacao(DadosPublicacao dados) {
        if(dados == null) throw new IllegalArgumentException("Os dados não podem ser vazios!!");

        if(dados.patrocinador() == null || dados.patrocinador().isBlank()) {
            throw new NewsletterException("Erro: artigo publicitário exige um patrocinador informado!!");
        }

        return new ArtigoPublicitario(dados.titulo(), dados.autor(), dados.dataPublicacao(), dados.patrocinador());
    }
}
