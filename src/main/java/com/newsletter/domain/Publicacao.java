package com.newsletter.domain;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public interface Publicacao {
    DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    String renderizarConteudo();
    String getTitulo();
    String getAutor();
    LocalDate getDataPublicacao();

    /**
     * Método default para que toda a publicação já tenha um método embutido para formatar a data no formato brasileiro
     * @return A data padronizada.
    */
    default String formatarData() {
        return getDataPublicacao() != null ? getDataPublicacao().format(FORMATTER) : "Sem data!!";
    }
}
