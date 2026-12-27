package com.newsletter.observer;

import com.newsletter.domain.Publicacao;
import com.newsletter.exception.NewsletterException;
import com.newsletter.util.Validacao;
import java.util.Locale;

public class AssinanteEmail extends AssinanteBase {
    public AssinanteEmail(String nome, String email) {
        super(nome, validarEmail(email));
    }

    private static String validarEmail(String email) {
        String emailValidado = Validacao.validarTexto(email, "Email");
        if(!emailValidado.contains("@")) throw new NewsletterException("Email não contém o '@', tente novamente");
        /*
           Salva o email normalizado para caso a JVM estiver no locale Turco,
            o I não virar o caracter próprio deles além de não precisar de
            ficar a alocar espaço para nova String no equals() e no hashCode()
        */
        return emailValidado.toLowerCase(Locale.ROOT);
    }

    @Override
    public void receberPublicacao(Publicacao publicacao) {
        String mensagem = """
                [De %s]
                [Para %s <%s>]
                Chegou nova publicação!!%n
                %s
                """.formatted(publicacao.getAutor(), getNome(), getEmail(), publicacao.renderizarConteudo());
        System.out.println(mensagem);
    }

    public String getEmail() { return getContato(); }
}
