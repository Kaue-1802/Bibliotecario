package Sistema.Blibliotecario;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
	private List<Livro> livros = new ArrayList<>();
	private List<Autor> autores = new ArrayList<>();
	private List<Emprestimo> emprestimos = new ArrayList<>();
	
	public List<Livro> getLivros() {
		return livros;
	}
	public void setLivros(List<Livro> livros) {
		this.livros = livros;
	}
	public List<Autor> getAutores() {
		return autores;
	}
	public void setAutores(List<Autor> autores) {
		this.autores = autores;
	}
	public List<Emprestimo> getEmprestimos() {
		return emprestimos;
	}
	public void setEmprestimos(List<Emprestimo> emprestimos) {
		this.emprestimos = emprestimos;
	}
	
	//Metodo para cadastro de autor e adição a lista
	public void cadastrarAutor (String nome, int ano, int mes, int dia){
		Autor autor = new Autor(nome, LocalDate.of(ano, mes, dia));
		this.autores.add(autor);
	}
	
	//Metodo para cadastro de Libro e adição a lista
	public void cadastrarLivro (String titulo, Autor autor) {
		Livro livro = new Livro(titulo, autor);
		this.livros.add(livro);
	}
	
	//Sistema de busca
	public Autor buscarAutor (String nomeAutor) {
		for (Autor autor : autores) {
			if(autor.getNome().equals(nomeAutor)) {
				return autor;
			}
		}
		return null;
	}
	
	public Livro buscarLivro (String nomeLivro) {
		for (Livro livro : livros) {
			if(livro.getTitulo().equals(nomeLivro)) {
				return livro;
			}
		}
		return null;
	}
	
	public List<Autor> listarAutores () {
		return getAutores();
	}
	
	public List<Livro> listarLivros () {
		return getLivros();
	}
}
