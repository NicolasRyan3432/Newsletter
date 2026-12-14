package com.newsletter.domain;

import com.newsletter.util.Validacao;
import java.time.LocalDate;

public class ArtigoPublicitario extends Artigo {
    private String patrocinador;

    public ArtigoPublicitario(String titulo, String autor, String conteudo, LocalDate dataPublicacao, String patrocinador) {
        super(titulo, autor, conteudo, dataPublicacao);
        this.patrocinador = Validacao.validarTexto(patrocinador, "Patrocinador");
    }

    @Override
    public String renderizarConteudo() {
        return """
                [PUBLI] Promovido por: %s
                ----------------------
                Título: %s
                Autor: %s
                Data: %s
                Conteúdo:
                %s
                """.formatted(patrocinador, titulo, autor, formatarData(), conteudo);
    }

    public String getPatrocinador() {
        return patrocinador;
    }
    public void setPatrocinador(String patrocinador) {
        this.patrocinador = Validacao.validarTexto(patrocinador, "Patrocinador");
    }
}
