package factory;

import java.time.LocalDate;

public abstract class PublicacaoFactory {
    public abstract Publicacao criarPublicacao(String titulo, String autor, LocalDate dataPublicacao);
}
