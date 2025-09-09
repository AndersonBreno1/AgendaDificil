package agendadificil;

import java.util.Objects;

public class Estudante implements Comparable<Estudante> {
	
	private String nome;
	private String email;
	private int qtdEventos;
	private int pontos;
	
	public Estudante(String nome, String email) {
		this.nome = nome;
		this.email = email;
	}

	public String getNome() {
		return nome;
	}

	public String getEmail() {
		return email;
	}

	public int getQtdEventos() {
		return qtdEventos;
	}
	
	public int getPontos() {
		return pontos;
	}

	@Override
	public int hashCode() {
		return Objects.hash(email);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Estudante other = (Estudante) obj;
		return Objects.equals(email, other.email);
	}
	
	@Override
	public String toString() {
		return this.nome;
	}

	public String formataEstudante() {
		return "Nome: " + nome + "\nQuantidade de Eventos: " + qtdEventos + "\nQuantidade de Pontos: " + pontos;
	}

	@Override
	public int compareTo(Estudante o) {
		return o.getPontos() - this.pontos;
	}
	
	
}
