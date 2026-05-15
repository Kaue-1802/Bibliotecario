package Sistema.Blibliotecario;

import java.time.LocalDate;

public class Autor {
	private static int contador = 0;
	private int id;
	private String nome;
	private LocalDate dataNascimento;
	
	public Autor(String nome, LocalDate dataNascimento) {
		this.id = contador++;
		this.nome = nome;
		this.dataNascimento = dataNascimento;
	}
	
	
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public LocalDate getDataNascimento() {
		return dataNascimento;
	}
	public void setDataNascimento(LocalDate dataNascimento) {
		this.dataNascimento = dataNascimento;
	}



	@Override
	public String toString() {
		return "\nAutor id = " + id + 
				"\nNome = " + nome + 
				"\nData de Nascimento = " + dataNascimento;
	}
	
	
}
