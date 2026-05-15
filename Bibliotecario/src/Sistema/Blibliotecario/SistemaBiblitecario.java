package Sistema.Blibliotecario;

import java.time.LocalDate;
import java.util.Scanner;

public class SistemaBiblitecario {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Biblioteca biblioteca = new Biblioteca();
		int opcao;
		
		//Menu interativo
		do {
			 System.out.println("===== MENU PRINCIPAL =====");
	         System.out.println("1 - Cadastrar Autor");
	         System.out.println("2 - Cadastrar Livro");
	         System.out.println("3 - Listar Autores");
	         System.out.println("4 - Listar Livros");
	         System.out.println("0 - Sair");
	         System.out.print("Escolha uma opção: ");
	         
	         opcao = sc.nextInt();
	         sc.nextLine(); // consumir quebra de linha
	         
	         switch (opcao) {
	         case 1:
	        	 System.out.println("Cadastro de Autor...");
	 				System.out.print("Nome do autor: ");
	 				String nome = sc.nextLine();
		        
	 				System.out.print("Ano de nascimento: ");
	 				int ano = sc.nextInt();
	 				System.out.print("Mês de nascimento: ");
	 				int mes = sc.nextInt();
	 				System.out.print("Dia de nascimento: ");
	 				int dia = sc.nextInt();
	 				sc.nextLine();
		        
	 				biblioteca.cadastrarAutor(nome, ano, mes, dia);
	             break;
	         case 2:
	             	System.out.println("Cadastro de Livro...");
	             	System.out.println("titulo do Livro: ");
	             	String titulo = sc.nextLine();
	             	System.out.println("Nome do Autor: ");
	             	String nomeAutor = sc.nextLine();
	             	sc.nextLine();
	             
	             	biblioteca.cadastrarLivro(titulo, biblioteca.buscarAutor(nomeAutor));
	             break;
	         case 3:
	             System.out.println("Listando Autores...");
	             System.out.println(biblioteca.listarAutores());
	             break;
	         case 4:
	             System.out.println("Listando Livros...");
	             System.out.println(biblioteca.listarLivros());
	             break;
	         case 0:
	             System.out.println("Saindo do sistema...");
	             break;
	         default:
	             System.out.println("Opção inválida!");
	         }
				} while (opcao != 0);
				sc.close();
		
		}
}
