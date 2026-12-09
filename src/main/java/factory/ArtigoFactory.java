package factory;

import java.time.LocalDate;

public class ArtigoFactory extends PublicacaoFactory {
    @Override
    public Publicacao criarPublicacao(String titulo, String autor, LocalDate dataPublicacao) {
        return new Artigo(titulo, autor, dataPublicacao);
    }
}
