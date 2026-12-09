package factory;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class ArtigoPublicitario extends Artigo {
    private String patrocinador;

    public ArtigoPublicitario(String titulo, String autor, LocalDate dataPublicacao, String patrocinador) {
        super(titulo, autor, dataPublicacao);
        this.patrocinador = patrocinador;
    }

    @Override
    public String renderizarConteudo() {
        return """
                [PUBLI] Promovido por: %s
                ----------------------
                Título: %s
                Autor: %s
                Data: %s
                """.formatted(patrocinador, titulo, autor, formatarData());
    }

    public String getPatrocinador() {
        return patrocinador;
    }
    public void setPatrocinador(String patrocinador) {
        this.patrocinador = patrocinador;
    }
}
