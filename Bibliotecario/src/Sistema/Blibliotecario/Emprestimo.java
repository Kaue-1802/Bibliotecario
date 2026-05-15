package Sistema.Blibliotecario;

import java.time.LocalDateTime;

public class Emprestimo {
	private static int contador = 0;
	private int id;
	private Livro livro;
	private String nomeCliente;
	private LocalDateTime dataEmprestimo;
	private LocalDateTime dataDevolucao;
	
	
	public Emprestimo(Livro livro, String nomeCliente) {
		this.id = contador++;
		this.livro = livro;
		this.nomeCliente = nomeCliente;
	}
	
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public Livro getLivro() {
		return livro;
	}
	public void setLivro(Livro livro) {
		this.livro = livro;
	}
	public String getNomeCliente() {
		return nomeCliente;
	}
	public void setNomeCliente(String nomeCliente) {
		this.nomeCliente = nomeCliente;
	}
	public LocalDateTime getDataEmprestimo() {
		return dataEmprestimo;
	}
	public void setDataEmprestimo(LocalDateTime dataEmprestimo) {
		this.dataEmprestimo = dataEmprestimo;
	}
	public LocalDateTime getDataDevolucao() {
		return dataDevolucao;
	}
	public void setDataDevolucao(LocalDateTime dataDevolucao) {
		this.dataDevolucao = dataDevolucao;
	}
	
	public void emprestarLivro() {
		if(livro.isDisponivel()) {
			livro.setDisponivel(false);
			setDataEmprestimo(LocalDateTime.now());
			System.out.println("Livro reservado com sucesso!");
		} else {
			System.out.println("Este livro não está disponivel!");
		}
	}


	@Override
	public String toString() {
		return "\nEmprestimo id : " + id 
				+ "\nlivro : " + livro
				+ "\nNome do Cliente : " + nomeCliente
				+ "\nData do Emprestimo : " + dataEmprestimo
				+ "\nData da Devolucao : " + dataDevolucao;
	}
	
	
	
}
