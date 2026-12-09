package com.newsletter.domain;

import java.time.LocalDate;

public interface Publicacao {
    String renderizarConteudo();
    String getTitulo();
    String getAutor();
    LocalDate getDataPublicacao();
}
