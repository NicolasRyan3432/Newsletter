package com.newsletter.util;

import com.newsletter.exception.NewsletterException;

public final class Validacao {
    private Validacao() {}

    public static String validarTexto(String valor, String nomeCampo) {
        if(valor == null || valor.isBlank()) {
            throw new NewsletterException("O campo '%s' não pode estar vazio!!".formatted(nomeCampo));
        }
        return valor.strip();
    }

    // Mesmo que o valor não seja utilizado, o dado entra e sai com o mesmo tipo (Array para Array)
    public static <T> T validarNaoNulo(T valor, String nomeCampo) {
        if(valor == null) {
            throw new NewsletterException("O campo '%s' não pode estar vazio!!".formatted(nomeCampo));
        }
        return valor;
    }
}
