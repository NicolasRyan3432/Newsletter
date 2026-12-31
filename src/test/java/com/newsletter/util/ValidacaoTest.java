package com.newsletter.util;

import java.time.format.DateTimeFormatter;
import java.time.LocalDate;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.*;
import static org.junit.jupiter.api.Assertions.*;
import com.newsletter.exception.NewsletterException;

@DisplayName("ValidaçãoTest")
public class ValidacaoTest {

    @Test
    @DisplayName("ValidouTexto -> Verifica se o texto foi validado.")
    void testValidaTexto() {
        assertEquals(
                "Java",
                Validacao.validarTexto("   Java  ", "Teste"),
                "Texto '  Java ' deveria ter sido transformado em 'Java' sem espaços!"
        );
    }

    @ParameterizedTest(name = "Testando com: ''{0}''")
    @NullAndEmptySource
    @ValueSource(strings = {"  ", "\t"})
    @DisplayName("DeveEstourarErroParaTexto -> Deve mostrar NewsletterException para textos inválidos.")
    void testDeveEstourarErroParaTexto(String texto) {
        assertThrows(
                NewsletterException.class,
                () -> Validacao.validarTexto(texto, "Texto"),
                "Deveria ter estourado NewsletterException!"
        );
    }

    @Test
    @DisplayName("testTransformaDatasValidas -> Deve passar no formato dd/MM/yyyy quanto dd-MM-yyyy")
    void testValidaDatas() {
        LocalDate amanha = LocalDate.now().plusDays(1);
        String amanhaStr1 = amanha.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        String amanhaStr2 = amanha.format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));
        assertEquals(amanha, Validacao.parsearData(amanhaStr1), "%s (amanha) deveria ser igual à %s (amanhaStr1)".formatted(amanha, amanhaStr1));
        assertEquals(amanha, Validacao.parsearData(amanhaStr2), "%s (amanha) deveria ser igual à %s (amanhaStr2)".formatted(amanha, amanhaStr2));
    }

    @ParameterizedTest(name = "Testando com: ''{0}''")
    @NullAndEmptySource
    @ValueSource(strings = {"Data", "29/02/2027", "28/02/2026"})
    @DisplayName("testDeveEstourarErroParaData -> Checa os cinco possíveis erros em relação a data.")
    void testDeveEstourarErroParaData(String data) {
        assertThrows(NewsletterException.class, () -> Validacao.parsearData(data), "Deveria ter estourado NewsletterException!!");
    }
}
