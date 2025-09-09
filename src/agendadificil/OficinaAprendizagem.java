package agendadificil;

public class OficinaAprendizagem extends Evento{
	
	private int duracao;
	private boolean certificado;
	
	public OficinaAprendizagem(String titulo, String descricao, String data, int qtdMax, int duracao, boolean certificado) {
		super(titulo, descricao, data, qtdMax);
		this.duracao = duracao;
		this.certificado = certificado;
	}
	
	
	
}
