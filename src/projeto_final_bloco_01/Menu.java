package projeto_final_bloco_01;

import java.util.Scanner;
import projeto_final_bloco_01.model.Livro;
import projeto_final_bloco_01.model.Fisico;
import projeto_final_bloco_01.model.Ebook;


public class Menu {
	private static final Scanner leia = new Scanner(System.in);


	public static void main(String[] args) {
		
			
		Fisico f1 = new Fisico(2, "Nunca Minta", "Freida", 1, 45.90f, "isbn");
		f1.visualizar();
		
		Ebook e1 = new Ebook(3, "O Diário de Anne Frank", "Anne Frank", 2, 29.90f, "epub");
		e1.visualizar();

		int opcao;
		
		while (true) {

			System.out.println("*****************************************************");
			System.out.println("                                                     ");
			System.out.println("                LIVRARIA MIABOOK                     ");
			System.out.println("                                                     ");
			System.out.println("*****************************************************");
			System.out.println("                                                     ");
			System.out.println("            1 - Cadastrar produto                    ");
			System.out.println("            2 - Listar produtos                      ");
			System.out.println("            3 - Atualizar produto                    ");
			System.out.println("            4 - Excluir produto                      ");
			System.out.println("            0 - Sair                                 ");
			System.out.println("                                                     ");
			System.out.println("*****************************************************");
			System.out.println("Entre com a opção desejada:                          ");
			System.out.println("                                                     ");

			opcao = leia.nextInt();

			if (opcao == 0) {
				System.out.println("\nLivraria MiaBook - O seu lugar de comprar livros!");
				sobre();
                 leia.close();
				System.exit(0);
			}

			switch (opcao) {
				case 1:
					System.out.println("Cadastrar livro\n\n");
					keyPress();
					break;
				case 2:
					System.out.println("Listar todos os livros\n\n");
					keyPress();

					break;
				case 3:
					System.out.println("Atualizar livro\n\n");
					keyPress();

					break;
				case 4:
					System.out.println("Excluir um livro\n\n");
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
	
	public static void keyPress() {
		System.out.println("\nPressione Enter para continuar...");
		leia.nextLine();
	}
}
