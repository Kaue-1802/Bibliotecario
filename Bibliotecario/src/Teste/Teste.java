package Teste;

import java.time.LocalDate;
import java.util.Scanner;

import Sistema.Blibliotecario.Autor;
import Sistema.Blibliotecario.Biblioteca;
import Sistema.Blibliotecario.Emprestimo;
import Sistema.Blibliotecario.Livro;

public class Teste {

	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	Biblioteca biblioteca = new Biblioteca();
	
	
	Autor autor1 = new Autor("Machado de Assis", LocalDate.of(1839, 6, 21));
	biblioteca.getAutores().add(autor1);
	Autor autor2 = new Autor("José Saramago", LocalDate.of(1922, 11, 16));
	biblioteca.getAutores().add(autor2);
	Autor autor3 = new Autor("William Shakespeare", LocalDate.of(1564, 4, 23));
	biblioteca.getAutores().add(autor3);
	
	for(Autor listarAutores : biblioteca.getAutores()) {
		System.out.println(listarAutores);
	}
	System.out.println("===================================================================================================");
	Autor autorEscolhido = biblioteca.getAutores().get(0);
    System.out.println(autorEscolhido);
    System.out.println("===================================================================================================");
    
    Livro livro0 = new Livro("Dom Casmurro", autorEscolhido);
    biblioteca.getLivros().add(livro0);
    System.out.println(biblioteca.getLivros());
    System.out.println("===================================================================================================");
	//System.out.println(biblioteca.getAutores().equals("Machado de Assis"));
	
    
    Livro livroEscolhido = biblioteca.getLivros().get(0);
    Emprestimo emprestimo0 = new Emprestimo(livroEscolhido, "Carlos");
    biblioteca.getEmprestimos().add(emprestimo0);
    System.out.println(biblioteca.getEmprestimos());
    
	
	}
	
	
	
}
