package com.alura.literalura;

import com.alura.literalura.model.Autor;
import com.alura.literalura.model.Livro;
import com.alura.literalura.service.AutorService;
import com.alura.literalura.service.GutendexService;
import com.alura.literalura.service.LivroService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;
import java.util.Scanner;

@SpringBootApplication
public class LiteraluraApplication implements CommandLineRunner {

    private final GutendexService gutendexService;
    private final LivroService livroService;
    private final AutorService autorService;

    public LiteraluraApplication(
            GutendexService gutendexService,
            LivroService livroService,
            AutorService autorService
    ) {
        this.gutendexService = gutendexService;
        this.livroService = livroService;
        this.autorService = autorService;
    }

    public static void main(String[] args) {
        SpringApplication.run(LiteraluraApplication.class, args);
    }

    @Override
    public void run(String... args) {
        Scanner scanner = new Scanner(System.in);
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("""
                    ===== LITERALURA =====
                    1 - Buscar e salvar livros pelo título
                    2 - Listar livros salvos
                    3 - Listar livros por idioma
                    4 - Listar autores vivos em determinado ano
                    0 - Sair
                    """);

            try {
                opcao = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Digite um número válido.");
                continue;
            }

            switch (opcao) {
                case 1 -> buscarESalvarLivro(scanner);
                case 2 -> listarLivrosSalvos();
                case 3 -> listarLivrosPorIdioma(scanner);
                case 4 -> listarAutoresVivos(scanner);
                case 0 -> System.out.println("Encerrando aplicação...");
                default -> System.out.println("Opção inválida.");
            }
        }
    }

    // ================= MÉTODOS =================

    private void buscarESalvarLivro(Scanner scanner) {
        System.out.print("Digite o título do livro: ");
        String titulo = scanner.nextLine();

        List<Livro> livros = gutendexService.buscarLivrosPorTitulo(titulo);

        if (livros.isEmpty()) {
            System.out.println("Nenhum livro encontrado.");
            return;
        }

        livros.forEach(livroService::salvar);
        System.out.println("Livros salvos com sucesso.");
    }

    private void listarLivrosSalvos() {
        List<Livro> livros = livroService.listarTodos();

        if (livros.isEmpty()) {
            System.out.println("Nenhum livro salvo.");
            return;
        }

        livros.forEach(l ->
                System.out.println(
                        l.getTitulo() + " | " +
                                l.getIdiomas() + " | " +
                                l.getAutor().getNome()
                )
        );
    }

    private void listarLivrosPorIdioma(Scanner scanner) {
        System.out.print("Digite o idioma (ex: en, fr, pt): ");
        String idioma = scanner.nextLine();

        List<Livro> livros = livroService.listarPorIdioma(idioma);

        if (livros.isEmpty()) {
            System.out.println("Nenhum livro encontrado para esse idioma.");
            return;
        }

        livros.forEach(l ->
                System.out.println(l.getTitulo())
        );
    }

    private void listarAutoresVivos(Scanner scanner) {
        System.out.print("Digite o ano: ");
        int ano;

        try {
            ano = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Ano inválido.");
            return;
        }

        List<Autor> autores = autorService.listarAutoresVivosNoAno(ano);

        if (autores.isEmpty()) {
            System.out.println("Nenhum autor encontrado para esse ano.");
            return;
        }

        autores.forEach(a ->
                System.out.println(
                        a.getNome() +
                                " (Nascimento: " + a.getAnoNascimento() +
                                ", Falecimento: " + a.getAnoFalecimento() + ")"
                )
        );
    }
}
