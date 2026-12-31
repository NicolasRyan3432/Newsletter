package com.newsletter.composite;

import java.time.LocalDate;
import java.util.List;
import com.newsletter.domain.ArtigoPublicitario;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import com.newsletter.domain.Artigo;
import com.newsletter.domain.Publicacao;
import com.newsletter.exception.NewsletterException;

@DisplayName("SeçãoTest")
public class SecaoTest {
    private Secao secaoPrincipal;

    @BeforeEach
    public void setUp() {
        secaoPrincipal = new Secao("Tech", "Nícolas", LocalDate.now());
    }

    @Test
    @DisplayName("testDeveSalvarPublicacao -> Verifica se a subseção e a publicação foram salvas.")
    void testDeveSalvarPublicacao() {
        Publicacao artigo = new Artigo("Artigo de teste", "Nícolas", "Um artigo de teste para ver se tá funcionando", LocalDate.now());
        Publicacao secao = new Secao("Java", "Nícolas",  LocalDate.now());
        secaoPrincipal.adicionarPublicacao(artigo);
        secaoPrincipal.adicionarPublicacao(secao);
        assertAll(
                () -> assertEquals(2, secaoPrincipal.getPublicacoes().size(), "A quantidade de publicações deveria ter aumentado em 2!!"),
                () -> assertEquals(1, secaoPrincipal.getSubsecoes().size(), "A quantidade de subseções deveria ter aumentado para 1!!"),
                () -> assertTrue(secaoPrincipal.getPublicacoes().contains(artigo), "A seção deveria ter o artigo inserido!!"),
                () -> assertTrue(secaoPrincipal.getPublicacoes().contains(secao), "A seção deveria ter a subseção inserida!!"),
                () -> assertFalse(secaoPrincipal.getSubsecoes().isEmpty(), "A seção deveria ter uma subseção!!")
        );
    }

    @Test
    @DisplayName("testLancaExcessaoAoCriarCicloRecursivo -> Estoura erro ao criar um ciclo recursivo na árvore do Composite.")
    void testLancaExcecaoAoCriarCicloRecursivo() {
        Secao secaoA = new Secao("Seção A", "Nícolas", LocalDate.now());
        Secao secaoB = new Secao("Seção B", "Nícolas", LocalDate.now());

        secaoPrincipal.adicionarPublicacao(secaoA);
        secaoPrincipal.adicionarPublicacao(secaoB);
        secaoA.adicionarPublicacao(secaoB); // adiciona mais um nível no composite
        assertAll(
                // Adicionando no terceiro nível da árvore
                () -> assertThrows(NewsletterException.class, () -> secaoA.adicionarPublicacao(secaoPrincipal), "Não deveria deixar recursão (secaoPrincipal -> secaoA -> secaoB -> secaoPrincipal)!!"),
                () -> assertThrows(NewsletterException.class, () -> secaoB.adicionarPublicacao(secaoPrincipal), "Não deveria deixar recursão (secaoPrincipal -> secaoB -> secaoPrincipal)!!")
        );
    }

    @Test
    void testLancaExcecaoAoAdicionarPublicacaoNula() {
        assertThrows(IllegalArgumentException.class, () -> secaoPrincipal.adicionarPublicacao(null), "Deveria ter estourado IllegalArguemntException ao tentar adicionar publicação nula!!");
    }
    @Test
    void testLancaExcecaoAoAdicionarPropriaSecao() {
        assertThrows(NewsletterException.class, () -> secaoPrincipal.adicionarPublicacao(secaoPrincipal), "Deveria ter estourado NewsletterException ao tentar adicionar a própria seção dentro dela mesma!!");
    }

    @Test
    void testLancaExcecaoAoAdicionarDuplicata() {
        Secao secaoA = new Secao("Seção A", "Nícolas", LocalDate.now());
        secaoPrincipal.adicionarPublicacao(secaoA);
        assertThrows(NewsletterException.class, () -> secaoPrincipal.adicionarPublicacao(secaoA), "Não deveria ter adicionado a seçãoA duas vezes!!");
    }

    @Test
    void testDevePegarTodasPublicacoes() {
        Secao secaoA = new Secao("Seção A", "Nícolas", LocalDate.now());
        Secao secaoB = new Secao("Seção B", "Nícolas", LocalDate.now());
        Secao secaoC = new Secao("Seção C", "Nícolas", LocalDate.now());
        Publicacao artigoA = new Artigo("ArtigoA", "Nícolas", "Conteúdo", LocalDate.now());
        Publicacao artigoB = new Artigo("ArtigoB", "Nícolas", "Conteúdo", LocalDate.now());

        secaoPrincipal.adicionarPublicacao(secaoA);
        secaoPrincipal.adicionarPublicacao(secaoB);
        secaoPrincipal.adicionarPublicacao(artigoA);

        secaoA.adicionarPublicacao(artigoA);
        secaoA.adicionarPublicacao(secaoB);
        secaoA.adicionarPublicacao(secaoC);

        secaoC.adicionarPublicacao(artigoB);

        secaoB.adicionarPublicacao(artigoA);
        secaoB.adicionarPublicacao(artigoB);
        assertEquals(11, secaoPrincipal.listarTodasPublicacoes().size(), "Deveria ter onze publicações no total!!!");
    }

    @Test
    void testDeveRemoverPublicacao() {
        Publicacao artigo = new ArtigoPublicitario("Teste", "Nícolas", "Teste de remoção", LocalDate.now(), "Nícolas");
        secaoPrincipal.adicionarPublicacao(artigo);
        secaoPrincipal.removerPublicacao(artigo);
        assertTrue(secaoPrincipal.getPublicacoes().isEmpty() && !secaoPrincipal.getPublicacoes().contains(artigo), "O artigo deveria ter sido removido!!");
    }

    @Test
    void testLancaExcecaoAoRemoverPublicacaoNula() {
        assertThrows(IllegalArgumentException.class, () -> secaoPrincipal.removerPublicacao(null), "Deveria ter estourado IllegalArguemntException ao tentar remover uma publicação nula!!");
    }

    @Test
    void testLancaExcecaoAoRemoverPublicacaoInexistente() {
        // Cria artigo, mas não o adiciona
        Publicacao artigo = new ArtigoPublicitario("Teste", "Nícolas", "Teste de remoção", LocalDate.now(), "Nícolas");
        assertThrows(NewsletterException.class, () -> secaoPrincipal.removerPublicacao(artigo), "Deveria ter estourado NewsletterException ao tentar remover uma publicação inexistente!!");
    }

    @Test
    void testDeveAcharSubsecao() {
        Secao secaoA = new Secao("Java", "Nícolas", LocalDate.now());
        secaoPrincipal.adicionarPublicacao(secaoA);

        assertTrue(secaoPrincipal.buscarSubsecao("JAva").isPresent(), "Deveria ter achado a subseção!!");
    }

    @Test
    void testNaoDeveAcharSubsecao() {
        Publicacao artigoA = new Artigo("ArtigoA", "Nícolas", "Conteúdo", LocalDate.now());
        secaoPrincipal.adicionarPublicacao(artigoA);
        assertFalse(secaoPrincipal.buscarSubsecao("Artigoa").isPresent(), "Não deveria ter transformado artigo em seção e nem achado!!");
    }

    @Test
    void testNaoDeveAdicionarEmListaDuplicata() {
        List<Publicacao> duplicata = secaoPrincipal.getPublicacoes();
        Publicacao artigoA = new Artigo("ArtigoA", "Nícolas", "Conteúdo", LocalDate.now());
        assertThrows(UnsupportedOperationException.class, () ->  duplicata.add(artigoA), "Não deveria ter deixado adicionar mais um artigo em lista duplicada de secaoPrincipal!!");
    }

    @Test
    void testDeveMostrarTituloDaPublicacao() {
        Publicacao artigoA = new Artigo("ArtigoA", "Nícolas", "Conteúdo", LocalDate.now());
        secaoPrincipal.adicionarPublicacao(artigoA);
        String texto = secaoPrincipal.renderizarConteudo();


        assertTrue(texto.contains(artigoA.getTitulo()), "Deveria ter aparecido o título do artigo ao chamar renderizarConteúdo()!!!");
    }

    @Test
    void testNaoDeveMostrarConteudoDePublicacao() {
        assertTrue(secaoPrincipal.renderizarConteudo().contains("Sem Publicações no momento..."), "Deveria ter aparecido 'Sem Publicações no momento...' ao chamar renderizarConteúdo()!!!");
    }
}
