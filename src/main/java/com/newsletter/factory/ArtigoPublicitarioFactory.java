package com.newsletter.factory;

import com.newsletter.domain.ArtigoPublicitario;
import com.newsletter.exception.NewsletterException;

/**
 * Classe fábrica concreta, retorna um ArtigoPublicitario
 */
public class ArtigoPublicitarioFactory extends PublicacaoFactory<ArtigoPublicitario> {
    @Override
    protected ArtigoPublicitario instanciar(DadosPublicacao dados) {
        if(dados.patrocinador() == null || dados.patrocinador().isBlank()) {
            throw new NewsletterException("Erro: artigo publicitário exige um patrocinador informado!!");
        }
        return new ArtigoPublicitario(dados.titulo(), dados.autor(), dados.conteudo(), dados.dataPublicacao(), dados.patrocinador());
    }
}
