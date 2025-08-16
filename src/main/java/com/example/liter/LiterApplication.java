package com.example.liter;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Scanner;

import com.example.liter.model.Autor;
import com.example.liter.model.Livro;
import com.example.liter.repository.AutorRepository;
import com.example.liter.repository.LivroRepository;
import com.example.liter.service.GutendexService;

@SpringBootApplication
public class LiterApplication implements CommandLineRunner {

	@Autowired
	private GutendexService gutendexService;

	@Autowired
	private LivroRepository livroRepository;

	@Autowired
	private AutorRepository autorRepository;

	public static void main(String[] args) {
		SpringApplication.run(LiterApplication.class, args);
	}

	@Override
	public void run(String... args) {
		Scanner sc = new Scanner(System.in);
		int opcao;

		do {
			System.out.println("\n=== MENU ===");
			System.out.println("1 - Buscar livro por título");
			System.out.println("2 - Listar todos os livros");
			System.out.println("3 - Listar autores");
			System.out.println("4 - Listar autores vivos em um ano");
			System.out.println("5 - Contar livros por idioma");
			System.out.println("0 - Sair");
			System.out.print("Opção: ");
			opcao = sc.nextInt();
			sc.nextLine();

			switch (opcao) {
				case 1 -> {
					System.out.print("Digite o título do livro: ");
					String titulo = sc.nextLine();
					Livro livro = gutendexService.buscarLivroPorTitulo(titulo);
					if (livro != null) {
						livroRepository.save(livro);
						System.out.println("Livro salvo: " + livro);
					} else {
						System.out.println("Nenhum livro encontrado.");
					}
				}
				case 2 -> livroRepository.findAll().forEach(System.out::println);
				case 3 -> autorRepository.findAll().forEach(System.out::println);
				case 4 -> {
					System.out.print("Digite o ano: ");
					int ano = sc.nextInt();
					autorRepository
							.findByAnoNascimentoLessThanEqualAndAnoFalecimentoGreaterThanEqual(ano, ano)
							.forEach(System.out::println);
				}
				case 5 -> {
					System.out.print("Digite o idioma (ex: en, pt, fr): ");
					String idioma = sc.nextLine();
					List<Livro> livros = livroRepository.findByIdioma(idioma);
					System.out.println("Quantidade de livros em " + idioma + ": " + livros.size());
				}
			}
		} while (opcao != 0);

		sc.close();
	}
}
