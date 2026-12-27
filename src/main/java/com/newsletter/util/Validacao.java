package com.newsletter.util;

import com.newsletter.exception.NewsletterException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

public final class Validacao {
    private Validacao() {}

    /*
        Cria um formatador próprio por conta que o formato STRICT do Resolver
        rejeita o formato yyyy e o formato SMART transforma 31 de fev. em 28 de fev. sem dar erro.
        Deixa passar tanto no formato 30/03/2026 quanto 30-03-2026
    */
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("[dd/MM/uuuu][dd-MM-uuuu]")
            .withResolverStyle(ResolverStyle.STRICT);

    public static String validarTexto(String valor, String nomeCampo) {
        if(valor == null || valor.isBlank()) {
            throw new NewsletterException("O campo '%s' não pode estar vazio!!".formatted(nomeCampo));
        }
        return valor.strip();
    }

    public static LocalDate validarData(LocalDate data) {
        validarNaoNulo(data, "Data");
        if(data.isBefore(LocalDate.now())) throw new NewsletterException("A data inserida não é válida, já passou do dia atual!!");
        return data;
    }

    public static LocalDate parsearData(String data) {
        // checa se é nula, se não retorna o valor já limpo de espaços
        data = validarTexto(data, "Data");

        try {
            LocalDate dataParse = LocalDate.parse(data, FORMATTER);
            return validarData(dataParse);
        }
        catch (DateTimeParseException e) {
            throw new NewsletterException("A data não pode ser convertida!!!");
        }
    }

    // Mesmo que o valor não seja utilizado, o dado entra e sai com o mesmo tipo (Array para Array)
    public static <T> T validarNaoNulo(T valor, String nomeCampo) {
        if(valor == null) {
            throw new NewsletterException("O campo '%s' não pode estar vazio!!".formatted(nomeCampo));
        }
        return valor;
    }
}
