package agendadificil;

public class Workshop extends Evento {
	
	private int duracao;

	public Workshop(String titulo, String descricao, String data, int qtdMax, int duracao) {
		super(titulo, descricao, data, qtdMax);
		this.duracao = duracao;
	}
	
	
	
}
