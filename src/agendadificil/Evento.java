package agendadificil;

import java.util.*;

public abstract class Evento {
	
	private String titulo; 
	private String descricao;
	private String data;
	private int qtdMax;
	private List<Estudante> participantes;
	
	public Evento(String titulo, String descricao, String data, int qtdMax) {
		this.titulo = titulo;
		this.descricao = descricao;
		this.data = data;
		this.qtdMax = qtdMax;
		this.participantes = new ArrayList<>();
	}

	public String getTitulo() {
		return titulo;
	}

	public String getDescricao() {
		return descricao;
	}

	public String getData() {
		return data;
	}

	public int getQtdMax() {
		return qtdMax;
	}
	
	public void verificaParticipante(Estudante e) {
		if (temParticipante(e)) throw new AgendaDificilException("Estudante já está participando.");
	}
	
	private boolean temParticipante(Estudante e) {
		for (Estudante participante : participantes) {
			if (participante.equals(e)) return true;
		}
		return false;
	}

	public void validaVaga() {
		if (participantes.size() >= qtdMax) throw new AgendaDificilException("Não há mais vagas.");
	}

	public boolean inscreverParticipante(Estudante estudante) {
		validaVaga();
		verificaParticipante(estudante);
		
		this.participantes.add(estudante);
		
		return true;
	}
}
