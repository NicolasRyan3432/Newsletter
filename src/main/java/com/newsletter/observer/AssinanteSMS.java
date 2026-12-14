package com.newsletter.observer;

import com.newsletter.domain.Publicacao;
import com.newsletter.exception.NewsletterException;
import com.newsletter.util.Validacao;

public class AssinanteSMS extends AssinanteBase {
    public AssinanteSMS(String nome, String telefone) {
        super(nome, validarTelefone(telefone));
    }

    private static String validarTelefone(String telefone) {
        String tel = Validacao.validarTexto(telefone, "Telefone");
        // valida telefone, tira todos os dígitos que não são números e compara se sobra 11 dígitos
        String digitos = tel.replaceAll("\\D", "");
        if(digitos.length() != 11) { throw new NewsletterException("O número de telefone deve conter 11 dígitos (+DD e prefixo da operadora)!! "); }
        return digitos;
    }

    @Override
    public void receberPublicacao(Publicacao publicacao) {
        String mensagem = """
                [SMS para %s (%s)]
                Chegou uma nova publicação, dê uma olhada:
                Título: %s
                Entre no website para ler a publicação.
                """.formatted(getNome(), getTelefone(), publicacao.getTitulo());
        System.out.println(mensagem);
    }

    public String getTelefone() { return getContato(); }
}
