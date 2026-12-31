package com.newsletter.composite;

import com.newsletter.domain.Publicacao;
import com.newsletter.exception.NewsletterException;
import com.newsletter.util.Validacao;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class Secao implements Publicacao {
    private String titulo;
    private String autor;
    private LocalDate dataPublicacao;
    private final List<Publicacao> publicacoes = new ArrayList<>();

    public Secao(String titulo, String autor, LocalDate dataPublicacao) {
        this.titulo = Validacao.validarTexto(titulo, "Título");
        this.autor = Validacao.validarTexto(autor, "Autor");
        this.dataPublicacao = Validacao.validarData(dataPublicacao);
    }
    
    @Override
    public String renderizarConteudo() {
        String conteudos = publicacoes.isEmpty()
                ? "Sem Publicações no momento...".indent(4)
                : publicacoes.stream()
                .map(Publicacao::renderizarConteudo)
                .map(texto -> texto.indent(4))
                .collect(Collectors.joining("\n"));

        return """
                Seção %s
                Responsável pela Seção: %s
                Conteúdos da Seção:
                %s
                """.formatted(titulo, autor, conteudos);
    }

    public void adicionarPublicacao(Publicacao publicacao) {
        if(publicacao == null) {
            throw new IllegalArgumentException("Erro: a publicação não pode ser vazia!!");
        }

        if(publicacao == this) {
            throw new NewsletterException("Erro: você não pode adicionar a mesma seção como subseção dela mesma!!");
        }

        if(publicacao instanceof Secao subSecao && subSecao.contemRecursivamente(this)) {
            throw new NewsletterException("Erro: essa seção já contém a seção atual");
        }

        if(publicacoes.contains(publicacao)) {
            throw new NewsletterException("Essa publicação já existe na seção!!");
        }

        publicacoes.add(publicacao);
    }

    public void removerPublicacao(Publicacao publicacao) {
        if(publicacao == null) {
            throw new IllegalArgumentException("Erro: A publicação está vazia!!");
        }

        // tenta remover, se não achar, devolve erro.
        if(!publicacoes.remove(publicacao)) {
            throw new NewsletterException("Erro: não existe essa publicação!!");
        }
    }

    /**
     * Verifica se a publicação adicionada é recursiva (A -> B -> A)
     * @param alvo publicação adicionada
     * @return boolean
     */
    private boolean contemRecursivamente(Publicacao alvo) {
        // percorre a lista de publicações da lista atual
        for(Publicacao item: this.publicacoes) {
            // se o item atual for igual ao alvo (publicação)
            if(item == alvo) { return true; }

            // se o item for uma subseção e a subseção contem o alvo (a seção inserida) dentro da subseção
            if(item instanceof Secao subSecao && subSecao.contemRecursivamente(alvo)) { return true; }
        }
        return false;
    }

    /**
     * Busca uma subseção numa Seção com a finalidade de não ter que percorrer um laço for
     * e fazer casting para Secao em cada Publicacao na Main
     * @param titulo nome da subseção a se achar
     * @return optional<>Seção
     */
     public Optional<Secao> buscarSubsecao(String titulo) {
        // transforma em uma stream, filtra pelos itens que são instâncias de Secao
        // e mapeia pela conversão do valor para Secao e pega o primeiro valor (que
        // retorna um Optional<Secao>
        return publicacoes.stream()
                .filter(Secao.class::isInstance)
                .map(valor -> (Secao) valor)
                .filter(secao -> secao.getTitulo().equalsIgnoreCase(titulo))
                .findFirst();
    }

    @Override
    public String getTitulo() { return titulo; }

    @Override
    public String getAutor() { return autor; }

    @Override
    public LocalDate getDataPublicacao() { return dataPublicacao; }

    public void setTitulo(String titulo) { this.titulo = titulo; }

    /**
     * Retorna cópia de publicações para que na classe cliente não modifique a lista original.
     * @return cópia da lista de publicações
     */
    public List<Publicacao> getPublicacoes() { return List.copyOf(publicacoes); }

    /**
     * Retorna todas as subseções numa só seção
     * @return Uma lista contendo todas as subseções
     */
    public List<Secao> getSubsecoes() {
        return publicacoes.stream()
                .filter(Secao.class::isInstance)
                .map(Secao.class::cast)
                .toList();
    }

    /**
     * Método helper para pegar todas as publicações de dentro da lista interna da seção.
     * @return {@code List<Publicacao>}
     */
    public List<Publicacao> listarTodasPublicacoes() {
        List<Publicacao> todasPublicacoes = new ArrayList<>();
        /*
            DPS: Busca por Profundidade, percorre a lista de publicações do item atual,
            adiciona tudo dentro de todasPublicacoes e se o item atual for uma Seção,
            manda percorrer nessa subseção, puxa todos os itens de dentro e depois
            volta para a seção atual.
         */
        for(Publicacao item: this.publicacoes) {
            todasPublicacoes.add(item);
            if(item instanceof Secao sub) {
                todasPublicacoes.addAll(sub.listarTodasPublicacoes());
            }
        }

        return todasPublicacoes;
    }

    public void setDataPublicacao(LocalDate dataPublicacao) { this.dataPublicacao = dataPublicacao; }
    public void setAutor(String autor) { this.autor = autor; }
}
