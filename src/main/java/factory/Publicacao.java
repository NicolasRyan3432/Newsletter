package factory;

import java.time.LocalDate;

public interface Publicacao {
    String renderizarConteudo();
    String getTitulo();
    String getAutor();
    LocalDate getDataPublicacao();
}
