package com.newsletter.observer;

import com.newsletter.domain.Publicacao;
import com.newsletter.exception.NewsletterException;
import com.newsletter.util.Validacao;
import java.util.ArrayList;
import java.util.List;

/**
 * Contém a lista para todos os Assinantes e o método de notificar cada Assinante
 */
public class PublicadorNewsletter {
    private final List<Assinante> assinantes = new ArrayList<>();
    private final List<Publicacao> historico = new ArrayList<>();

    public void inscrever(Assinante assinante) {
        Validacao.validarNaoNulo(assinante, "Assinante");
        if(assinantes.contains(assinante)) throw new NewsletterException("Já existe um assinante inscrito com essa forma de contato!!");
        assinantes.add(assinante);

    }

    public void desinscrever(Assinante assinante) {
        Validacao.validarNaoNulo(assinante, "Assinante");
        if(!assinantes.remove(assinante)) throw new NewsletterException("Erro: Não existe esse assinante!!");
    }

    public void publicar(Publicacao publicacao) {
        Validacao.validarNaoNulo(publicacao, "Publicação");
        historico.add(publicacao);
        notificar(publicacao);
    }

    private void notificar(Publicacao publicacao) {
        for(Assinante assinante : assinantes) {
            assinante.receberPublicacao(publicacao);
        }
    }

    public List<Publicacao> getHistorico() { return List.copyOf(historico); }
    public List<Assinante> getAssinantes() { return List.copyOf(assinantes); }
}
