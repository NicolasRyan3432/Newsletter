package com.newsletter.cli;

import com.newsletter.composite.Secao;
import com.newsletter.domain.Publicacao;
import com.newsletter.exception.NewsletterException;
import com.newsletter.factory.*;
import com.newsletter.observer.*;
import com.newsletter.util.Validacao;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;


public final class NewsletterCLI {
    public NewsletterCLI() {}

    private final Scanner scanner = new Scanner(System.in);
    private final ArtigoFactory artigoFactory = new ArtigoFactory();
    private final ArtigoPublicitarioFactory publicitarioFactory = new ArtigoPublicitarioFactory();
    private final SecaoPadraoFactory  secaoPadraoFactory = new SecaoPadraoFactory();
    private final List<Publicacao> publicacoes = new ArrayList<>();
    private final PublicadorNewsletter publicador = new PublicadorNewsletter();

    private int lerInteiro() {
        try { return Integer.parseInt(scanner.nextLine().strip()); }
        catch (NumberFormatException e) { throw new NumberFormatException("Erro, o valor inserido não é um número válido!!"); }
    }
    private String lerTexto() { return scanner.nextLine().strip(); }

    private int menu() {
        System.out.println();
        System.out.print("""
                +--------------------------------------------------------------+
                | Escolha uma opção:                                           |
                | 1-- Criar uma publicação           --                        |
                | 2-- Adicionar em seção             --                        |
                | 3-- Visualizar publicações         --                        |
                | 4-- Inscrever assinante            --                        |
                | 5-- Desinscrever assinante         --                        |
                | 6-- Visualizar assinantes          --                        |
                | 7-- Disparar notificação           --                        |
                | 8-- Ver histórico de envios        --                        |
                | 9-- Carregar dados de demonstração --                        |
                | 0-- Sair                           --                        |
                +--------------------------------------------------------------+
                Opção:\s""");
        return lerInteiro();
    }

    private Secao escolherSubsecao(Secao atual) {
        while (true) {
            // pega as subseções da seção atual caso não seja folha (não possuí subseções)
            List<Secao> subsecoes = atual.getSubsecoes();
            if (subsecoes.isEmpty()) return atual;

            System.out.printf("""
                    Deseja adicionar em?
                    0 - Adicionar direto em %s%n""", atual.getTitulo());
            for (int i = 0; i < subsecoes.size(); i++) {
                System.out.printf("%d - Entrar em '%s'%n", i + 1, subsecoes.get(i).getTitulo());
            }
            System.out.print("Escolha: ");
            int escolha =  lerInteiro() - 1;
            System.out.println();

            if(escolha == 0) return atual;
            if(escolha < 0 || escolha >= subsecoes.size()) {
                throw new NewsletterException("Essa opção para uma subseção não existe!!");
            }
            atual = subsecoes.get(escolha);
            System.out.println();
        }
    }

    private void criarPublicacao() {
        Publicacao novaPublicacao;
        System.out.println("--- CRIAR PUBLICAÇÃO ---");

        System.out.print("""
        Qual será o tipo de publicação?
        1- Artigo;
        2- Artigo Publicitário;
        3- Seção;
        4- Seção Padrão (contém as subseções: 'Patrocinados' e 'Destaques')
        Escolha:\s""");
        int tipo = lerInteiro();

        if(tipo < 1 || tipo > 4) { throw new NewsletterException("Tipo de publicação inválido!!!"); }

        System.out.print("Coloque o título: ");
        String titulo = lerTexto();
        System.out.print("Coloque o autor: ");
        String autor = lerTexto();
        System.out.print("Coloque a data de publicação (ex.: 20/12/2026 ou h para hoje): ");
        String data = lerTexto();

        LocalDate dataP = data.equalsIgnoreCase("h") ? LocalDate.now() : Validacao.parsearData(data);


        switch(tipo) {
            case 1 ->  {
                System.out.println("Coloque a descrição: ");
                String descricao = lerTexto();
                novaPublicacao = artigoFactory.criarPublicacao(DadosPublicacao.paraArtigo(titulo, autor, descricao, dataP));
            }
            case 2 -> {
                System.out.println("Coloque a descrição: ");
                String descricao = lerTexto();
                System.out.print("Coloque o nome do patrocinador: ");
                String patrocinador = lerTexto();
                Validacao.validarTexto(patrocinador, "Patrocinador");
                novaPublicacao = publicitarioFactory.criarPublicacao(new DadosPublicacao(titulo, autor, descricao, patrocinador, dataP));
            }
            case 3 -> novaPublicacao = new Secao(titulo, autor, dataP);
            case 4 -> novaPublicacao = secaoPadraoFactory.criarPublicacao(DadosPublicacao.paraSecao(titulo, autor, dataP));
            default -> throw new NewsletterException("Tipo de publicação inválido!!");
        }

        publicacoes.add(novaPublicacao);
        System.out.println("Publicação criada com sucesso!");
    }

    private void adicionarEmSecao() {
        System.out.println("--- ADICIONAR EM SEÇÃO ---");
        if(publicacoes.isEmpty()) throw new NewsletterException("Não há publicações cadastradas ainda!! Cadastre uma publicação e tente novamente!");

        List<Secao> secoes = publicacoes.stream()
                .filter(Secao.class::isInstance)
                .map(Secao.class::cast)
                .toList();

        if(secoes.isEmpty()) throw new NewsletterException("Não há Seções disponíveis!!");

        System.out.printf("Seções encontradas: %d%n", secoes.size());

        for(int i = 0; i < secoes.size(); i++) {
            System.out.printf("""
            %d- %s
            Responsável: %s
            Publicações na Seção: %d
            """, (i + 1), secoes.get(i).getTitulo(), secoes.get(i).getAutor(), secoes.get(i).getPublicacoes().size());
        }
        System.out.print("Escolha: ");
        int sEscolha = lerInteiro() - 1;
        System.out.println();

        if(sEscolha < 0 || sEscolha >= secoes.size()) {
            throw new NewsletterException("O número não existe na lista acima, tente novamente!");
        }

        Secao secaoEscolhida  = escolherSubsecao(secoes.get(sEscolha));

        /*
            tira de dentro do filter da stream a parte: secaoEscolhida.getPublicacoes()
            por conta de que toda a vez que itera sobre a stream, é criado uma lista (List.copyOf) para cada elemento
            de dentro da lista de secaoEscolhida.
        */
        Set<Publicacao> jaNaSecao = Set.copyOf(secaoEscolhida.getPublicacoes());
        List<Publicacao> disponiveis = publicacoes.stream()
                .filter(p -> p != secaoEscolhida && !jaNaSecao.contains(p)).toList();

        if(disponiveis.isEmpty()) {
            throw new NewsletterException("Não há publicações disponíveis para adicionar nessa seção!!");
        }

        System.out.printf("Ok, agora escolha qual publicação adicionar na seção %s:%n%n ",  secaoEscolhida.getTitulo());

        for (int i = 0; i < disponiveis.size(); i++) {
            Publicacao p =  disponiveis.get(i);
            System.out.printf("""
            %d- %s
            Responsável: %s
            Data de publicação: %s%n
            """, (i + 1), p.getTitulo(), p.getAutor(), p.formatarData());
        }
        System.out.print("Escolha: ");
        int pEscolha = lerInteiro() - 1;
        System.out.println();

        if(pEscolha < 0 || pEscolha >= disponiveis.size()) {
            throw new NewsletterException("O número não existe na lista acima, tente novamente!");
        }

        secaoEscolhida.adicionarPublicacao(disponiveis.get(pEscolha));
        System.out.println("Publicação adicionada em seção com sucesso!");
    }

    private void visualizarPublicacoes() {
        System.out.println("--- VISUALIZAR PUBLICAÇÕES ---");
        if(publicacoes.isEmpty()) throw new NewsletterException("Não existem publicações cadastradas!!");

        List<Secao> secoes = publicacoes.stream().filter(Secao.class::isInstance).map(Secao.class::cast).toList();
        /*
            flatMap reduz o Stream<List<Publicacao>> gerado pelo getPublicacoes().stream() em um Stream<Publicacao>
            após isso o collect() ajunta tudo isso num Set
        */
        Set<Publicacao> jaNaSecao = secoes.stream().flatMap(s -> s.listarTodasPublicacoes().stream()).collect(Collectors.toSet());
        List<Publicacao> publi = publicacoes.stream().filter(p -> !(p instanceof Secao) && !jaNaSecao.contains(p)).toList();

        if(secoes.isEmpty()) System.out.println("Não há seções cadastradas!!");
        else {
            System.out.println("Conteúdo das seções: ");
            System.out.println();
            for(Secao atual : secoes) {
                System.out.println(atual.renderizarConteudo());
            }
        }

        if(!publi.isEmpty()) {
            System.out.println("Conteúdo das publicações: ");
            System.out.print(publi.stream()
                    .map(Publicacao::renderizarConteudo)
                    .map(texto -> texto.indent(4))
                    .collect(Collectors.joining("\n")));
        }
    }

    private void inscreverAssinante() {
        Assinante assinante;
        System.out.println("--- INSCREVER ASSINANTE ---");

        System.out.print("Coloque o seu nome: ");
        String nome = lerTexto();

        System.out.println("De qual modo você deseja se inscrever na newsletter?");
        System.out.println("1- Por Email");
        System.out.println("2- Por Telefone");
        System.out.print("Escolha: ");
        int opcao = lerInteiro();

        switch(opcao) {
            case 1 -> {
                System.out.print("Coloque o seu email: ");
                String email = lerTexto();
                assinante = new AssinanteEmail(nome, email);
            }
            case 2 -> {
                System.out.print("Coloque o seu número de telefone: ");
                String tel = lerTexto();
                assinante = new AssinanteSMS(nome, tel);
            }
            default -> throw new NewsletterException("Não existe esse modo de inscrição, tente novamente!");
        }

        publicador.inscrever(assinante);
        System.out.println("O cadastro foi realizado com sucesso!");
    }

    private void desinscreverAssinante() {
        System.out.println("--- DESINSCREVER ASSINANTE ---");
        List<Assinante> assinantes = publicador.getAssinantes();

        if(assinantes.isEmpty()) throw new NewsletterException("Não há assinantes para serem removidos!");

        System.out.println("Escolha um assinante para desinscrever: ");
        for(int i = 0; i < assinantes.size(); i++) {
            Assinante assinante = assinantes.get(i);
            System.out.printf("%d - %s%n", (i + 1), assinante.getNome());
        }

        System.out.print("Escolha: ");
        int escolha = lerInteiro() - 1;

        if(escolha < 0 || escolha >= assinantes.size()) {
            throw new NewsletterException("Essa opção para um assinante não existe!!");
        }

        publicador.desinscrever(assinantes.get(escolha));
        System.out.println("O assinante foi removido com sucesso!");
    }

    private void visualizarAssinantes() {
        System.out.println("-- VISUALIZAR ASSINANTES ---");
        List<Assinante> assinantes = publicador.getAssinantes();

        if(assinantes.isEmpty()) throw new NewsletterException("Não há assinantes inscritos ainda!!");

        for (int i = 0; i < assinantes.size(); i++) {
            System.out.printf("""
                              %d- %s
                              Contato: %s%n
                              """, (i + 1), assinantes.get(i).getNome(), assinantes.get(i).getContato());
        }
    }

    private void notificarAssinantes() {
        System.out.println("--- DISPARAR NOTIFICAÇÃO ---");
        if(publicacoes.isEmpty()) throw new NewsletterException("Não há publicações cadastradas ainda!! Cadastre uma publicação e tente novamente!");
        if(publicador.getAssinantes().isEmpty()) throw new NewsletterException("Não há assinantes cadastrados no momento, cadastre um assinante e tente novamente!!");
        System.out.println("Escolha uma publicação para notificar os assinantes sobre ela:\n ");


        for (int i = 0; i < publicacoes.size(); i++) {
            String tipo = publicacoes.get(i) instanceof Secao ? "Seção" : "Publicação";
            System.out.printf("""
                    %d - %s '%s'
                    Data de publicação: %s%n
                    """, i+1, tipo, publicacoes.get(i).getTitulo(), publicacoes.get(i).formatarData());
        }

        System.out.print("Escolha: ");
        int escolha = lerInteiro() - 1;
        if(escolha < 0 || escolha >= publicacoes.size()) {
            throw new NewsletterException("O número não existe na lista acima, tente novamente!");
        }
        System.out.println();
        System.out.printf("Notificação disparada para %d assinante(s)!%n%n", publicador.getAssinantes().size());

        publicador.publicar(publicacoes.get(escolha));
    }

    private void verHistorico() {
        System.out.println("--- VER HISTÓRICO DE ENVIOS ---");
        List<Publicacao>  historico =  publicador.getHistorico();
        if(historico.isEmpty()) {
            throw new NewsletterException("""
                    Não há histórico de notificações!!
                    Verifique se há pelo menos um assinante cadastrado e tente novamente utilizando a opção 7 do menu.
                    """);
        }
        System.out.println();

        for(int i = 0; i < historico.size(); i++) {
            System.out.printf("""
                    Envio nº %d:
                    Título: %s
                    Autor: %s
                    Data da publicação: %s%n
                    """, (i + 1), historico.get(i).getTitulo(), historico.get(i).getAutor(), historico.get(i).formatarData());
        }
    }

    private void demo() {
        Assinante assinanteEmail = new AssinanteEmail("Nícolas", "nicolas@gmail.com");
        Assinante assinanteTel = new AssinanteSMS("João", "(66) 99245-0032");

        Secao secao =  secaoPadraoFactory.criarPublicacao(DadosPublicacao.paraSecao("Escolhas do dia", "Sther", LocalDate.now()));
        Publicacao artigo = artigoFactory.criarPublicacao(
                DadosPublicacao.paraArtigo(
                    "Melhor ar-condicionado Inverter: 10 opções do barato ao top para comprar",
                    "Sther",
                    "De modelos compactos para quartos a aparelhos de 18.000 BTUs para ambientes maiores, a seleção reúne opções com inteligência artificial e recursos para economizar energia",
                    LocalDate.now()
                ));
        Publicacao publicitario = publicitarioFactory.criarPublicacao(
                new DadosPublicacao(
                    "7 celulares de 2026 que se destacaram pela bateria nos testes do TechTudo",
                    "Sther",
                    "Aparelhos de diferentes marcas e categorias se destacam pela longa autonomia, bom desempenho e ficha técnica competitiva; preços dos modelos variam de R$ 2.572 a R$ 18.049",
                    "TechTudo",
                    LocalDate.now()
                ));

        secao.buscarSubsecao("Destaques").orElseThrow(() -> new NewsletterException("Subseção 'Destaques' não encontrada!")).adicionarPublicacao(artigo);
        secao.buscarSubsecao("Patrocinados").orElseThrow(() -> new NewsletterException("Subseção 'Patrocinados' não encontrada!")).adicionarPublicacao(publicitario);
        if(!publicador.getAssinantes().contains(assinanteEmail)) publicador.inscrever(assinanteEmail);
        if(!publicador.getAssinantes().contains(assinanteTel)) publicador.inscrever(assinanteTel);
        publicacoes.add(artigo);
        publicacoes.add(publicitario);
        publicacoes.add(secao);
        System.out.println("Os dados de demonstração foram criados com sucesso!!");
    }

    public void iniciar() {
        int op = -1;

        do {
            try {
                op = menu();

                switch (op) {
                    case 1 -> criarPublicacao();
                    case 2 -> adicionarEmSecao();
                    case 3 -> visualizarPublicacoes();
                    case 4 -> inscreverAssinante();
                    case 5 -> desinscreverAssinante();
                    case 6 -> visualizarAssinantes();
                    case 7 -> notificarAssinantes();
                    case 8 -> verHistorico();
                    case 9 -> demo();
                    case 0 -> System.out.println("Encerrando...");
                    default -> throw new NewsletterException("Não existe essa opção no menu, tente novamente!");
                }
            }
            catch (NewsletterException | NumberFormatException e) {
                System.out.printf("Ocorreu um erro, tente novamente.\nMensagem: %s%n", e.getMessage());
            }
        } while(op != 0);
        scanner.close();
    }
}
