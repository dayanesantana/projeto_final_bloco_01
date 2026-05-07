package projeto_final_bloco_01;

import java.util.InputMismatchException;
import java.util.Scanner;
import projeto_final_bloco_01.controller.LivroController;
import projeto_final_bloco_01.model.Ebook;
import projeto_final_bloco_01.model.Fisico;
import projeto_final_bloco_01.model.Livro;


public class Menu {
	private static final Scanner leia = new Scanner(System.in);
	private static final LivroController livroController = new LivroController();


	public static void main(String[] args) {
		
		//teste();
		
		int opcao;
		
		while (true) {

			System.out.println("*****************************************************");
			System.out.println("                                                     ");
			System.out.println("                LIVRARIA MIABOOK                     ");
			System.out.println("                                                     ");
			System.out.println("*****************************************************");
			System.out.println("                                                     ");
			System.out.println("            1 - Cadastrar livro                      ");
			System.out.println("            2 - Listar livros                        ");
			System.out.println("            3 - Atualizar livro                      ");
			System.out.println("            4 - Excluir livro                        ");
			System.out.println("            5 - Procurar livro                       ");
			System.out.println("            0 - Sair                                 ");
			System.out.println("                                                     ");
			System.out.println("*****************************************************");
			System.out.println("Entre com a opção desejada:                          ");
			System.out.println("                                                     ");

			try {			
			opcao = leia.nextInt();
			leia.nextLine();
			} catch (InputMismatchException e) {
				opcao = -1;
				System.out.println("\nDigite um número inteiro!");
				leia.nextLine();
			}

			if (opcao == 0) {
				System.out.println("\nLivraria MiaBook - O seu lugar de comprar livros!");
				sobre();
                 leia.close();
				System.exit(0);
			}

			switch (opcao) {
				case 1:
					System.out.println("Cadastrar livro\n\n");
					cadastrarLivro();
					keyPress();
					break;
				case 2:
					System.out.println("Listar todos os livros\n\n");
					listarLivros();
					keyPress();

					break;
				case 3:
					System.out.println("Atualizar livro\n\n");
					atualizarLivro();
					keyPress();
					break;
				case 4:
					System.out.println("Excluir um livro\n\n");
					deletarLivro();
					keyPress();
					break;
					
				case 5:
					System.out.println("Procurar um livro\n\n");
					procurar();
					keyPress();
					break;
				default:
					System.out.println("\nOpção Inválida!\n");
					keyPress();
					break;
			}
		}
	}
    
	public static void sobre() {
		System.out.println("\n*********************************************************");
		System.out.println("Projeto Desenvolvido por: ");
		System.out.println("Dayane Santana - dayanesantana59@gmail.com");
		System.out.println("github.com/dayanesantana");
		System.out.println("*********************************************************");
	}
	
	public static void listarLivros() {
		livroController.listarTodos();
	}
	
	public static void cadastrarLivro() {
		//System.out.println("Digite o código do livro: ");
		//int id = leia.nextInt();
		
		System.out.println("Digite o título do livro: ");
		//leia.skip("\\R");
		String titulo = leia.nextLine();
		
		System.out.println("Digite o autor do livro: ");
		//leia.skip("\\R");
		String autor = leia.nextLine();
		
		System.out.println("Digite o tipo do livro: (1 - Físico | 2 - Ebook)" );
		int tipo = leia.nextInt();
		
		System.out.println("Digite o valor: ");
		float preco = leia.nextFloat();
		
		switch (tipo) { 
		case 1 -> {
			System.out.println("Digite o IBSN: ");
			int ibsn = leia.nextInt();
			livroController.cadastrar(new Fisico(livroController.gerarId(), titulo, autor, tipo, preco, ibsn));
		}
		
		case 2 ->{
			System.out.println("Digite o formato: ");
			String formato = leia.nextLine();
			livroController.cadastrar(new Ebook(livroController.gerarId(), titulo, autor, tipo, preco, formato));
		}
		
		default ->{
			System.out.println("Tipo inválido!");
		}
		}
	}
	
	public static void teste() {
		livroController.cadastrar(new Fisico(livroController.gerarId(), "Nunca minta", "Freida", 1, 49.90f, 5412));
		livroController.cadastrar(new Fisico(livroController.gerarId(), "Namorado", "Freida", 1, 59.90f, 1234));
		livroController.cadastrar(new Ebook(livroController.gerarId(), "Diario de Anne Frank", "Anne Frank", 2, 49.90f, ".epub"));
		livroController.cadastrar(new Ebook(livroController.gerarId(), "Harry Potter", "JKR", 2, 39.90f, ".pdf"));


	}
	
	private static void atualizarLivro() {
		System.out.println("Digite o id do livro: ");
		int numero = leia.nextInt();
		leia.nextLine();
		Livro livro = livroController.buscarNaCollection(numero);
		
		if(livro != null) {
			String titulo = livro.getTitulo();
			String autor = livro.getAutor();
			int tipo = livro.getTipo();
			float preco = livro.getPreco();
			
			
			
			System.out.printf("Titulo atual: %s\nNovo Titulo (pressione ENTER para manter): ", titulo);
			String entrada = leia.nextLine();
			titulo = entrada.isEmpty() ? titulo : entrada;
			
			System.out.printf("Autor atual: %s\nNovo Autor (pressione ENTER para manter): ", autor);
			entrada = leia.nextLine();
			autor = entrada.isEmpty() ? autor : entrada;
			
			System.out.printf("Tipo atual: %d\nNovo Id (pressione ENTER para manter): ", tipo);
			entrada = leia.nextLine();
			tipo = entrada.isEmpty() ? tipo : Integer.parseInt(entrada);
			
			System.out.printf("Preço atual: %.2f\nNovo preço (pressione ENTER para manter): ", preco);
			entrada = leia.nextLine();
			preco = entrada.isEmpty() ? preco : Float.parseFloat(entrada.replace(',', '.'));
			
			switch (tipo) {
			case 1 -> {
				int ibsn = ((Fisico)livro).getIsbn();
				
				System.out.printf("IBSN atual: %d \nNovo IBSN (pressione ENTER para manter): ", ibsn);
				entrada = leia.nextLine();
				ibsn = entrada.isEmpty() ? ibsn : Integer.parseInt(entrada);
				
				livroController.atualizar(new Fisico(numero, titulo, autor, tipo,preco, ibsn));
			}
			
			case 2 -> {
				String formato = ((Ebook)livro).getFormato();
				
				System.out.printf("Formato atual: %d\nNovo formato (pressione ENTER para manter): ", formato);
				entrada = leia.nextLine();
				formato = entrada.isEmpty() ? formato : (entrada);
				
				livroController.atualizar(new Ebook(numero, titulo, autor, tipo, preco, formato));
			}
			
			default -> System.out.println("Tipo de formato inválido!");
			}
		} else {
			System.out.printf("\nO livro %d não foi encontrado!\n", numero);
		}
	}
	
	private static void deletarLivro() {
		System.out.println("Digite o número do id: ");
		int numero = leia.nextInt();
		leia.nextLine();
		
		System.out.println("\nTem certeza que deseja excluir esse livro? (S/N): ");
		String confirmacao = leia.nextLine();
		
		if(confirmacao.equalsIgnoreCase("S")){
			livroController.deletar(numero);
		} else {
			System.out.println("Operação Cancelada!");
		}
	}
	
	public static void procurar() {
		System.out.println("Digite o id do livro: ");
		int numero = leia.nextInt();
		leia.nextLine();
		
		livroController.procurar(numero);
	}
	public static void keyPress() {
		System.out.println("\nPressione Enter para continuar...");
		leia.nextLine();
	}
}
