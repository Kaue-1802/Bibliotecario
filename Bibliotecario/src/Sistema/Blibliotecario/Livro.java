package Sistema.Blibliotecario;

import java.time.LocalDateTime;

public class Livro {
	private static int contador = 0;
	private int id;
	private String titulo;
	private Autor autor;
	private boolean disponivel;
	private LocalDateTime dataCadastro;
	private LocalDateTime dataAtualização;
	
	
	
	public Livro(String titulo, Autor autor) {
		this.id = contador++;
		this.titulo = titulo;
		this.autor = autor;
		this.disponivel = true;
		this.dataCadastro = LocalDateTime.now();
		this.dataAtualização = LocalDateTime.now();
	}
	
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getTitulo() {
		return titulo;
	}
	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}
	public Autor getAutor() {
		return autor;
	}
	public void setAutor(Autor autor) {
		this.autor = autor;
	}
	public boolean isDisponivel() {
		return disponivel;
	}
	public void setDisponivel(boolean disponivel) {
		this.disponivel = disponivel;
	}
	public LocalDateTime getDataCadastro() {
		return dataCadastro;
	}
	public void setDataCadastro(LocalDateTime dataCadastro) {
		this.dataCadastro = dataCadastro;
	}
	public LocalDateTime getDataAtualização() {
		return dataAtualização;
	}
	public void setDataAtualização(LocalDateTime dataAtualização) {
		this.dataAtualização = dataAtualização;
	}


	@Override
	public String toString() {
		return "\nLivro ID: " + id
				+ "\nTitulo: " + titulo
				+ "\nAutor: " + autor
				+ "\nDisponivel: " + disponivel
				+ "\nData de Cadastro: " + dataCadastro
				+ "\nData de Atualização: " + dataAtualização;
	}
	
	
	
}
