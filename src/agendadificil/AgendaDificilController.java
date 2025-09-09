package agendadificil;

import java.util.*;

public class AgendaDificilController {
	
	private Map<String, Estudante> estudantes;
	private List<Evento> eventos;
	
	public AgendaDificilController() {
		this.estudantes = new HashMap<>();
	}
	
	public boolean cadastrarEstudante(String nome, String email) {
		validaParametro(email);
		validaParametro(nome);
		existeEstudante(email);
		
		this.estudantes.put(email, new Estudante(nome, email));
		
		return true;
	}
	
	public String exibirEstudante(String email) {
		validaParametro(email);
		
		return getEstudante(email).formataEstudante();
	}
	
	
	public int cadastrarPalestra(String titulo, String descricao, String data, int maxParticipantes) {
		validaParametro(data);
		validaParametro(descricao);
		validaParametro(titulo);
		
		this.eventos.add(new Palestra(titulo, descricao, data, maxParticipantes));
		
		return this.eventos.size();
	}

	public int cadastrarWorkshop(String titulo, String descricao, String data, int maxParticipantes, int duracao) {
		validaParametro(data);
		validaParametro(descricao);
		validaParametro(titulo);
		
		this.eventos.add(new Workshop(titulo, descricao, data, maxParticipantes, duracao));
		
		return this.eventos.size();
	}

	public int cadastrarOficinaAprendizagem(String titulo, String descricao, String data, int maxParticipantes, int duracao, boolean certificacao) {
		validaParametro(data);
		validaParametro(descricao);
		validaParametro(titulo);
		
		this.eventos.add(new OficinaAprendizagem(titulo, descricao, data, maxParticipantes, duracao, certificacao));
		
		return this.eventos.size();
	}
	
	
	public String[] listarEstudantes() {
		List<Estudante> listaEstudantes = new ArrayList<>(this.estudantes.values());
		
		Collections.sort(listaEstudantes);
		
		return emArray(listaEstudantes);
	}
	
	public boolean inscreverParticipanteEmEvento(String emailParticipante, int idEvento) {
		validaParametro(emailParticipante);
		estudanteNaoExiste(emailParticipante);
		
		return getEvento(idEvento).inscreverParticipante(getEstudante(emailParticipante));
	}
	
	private void estudanteNaoExiste(String emailParticipante) {
		if (!temEstudante(emailParticipante)) throw new AgendaDificilException("Estudante não existe.");
	}

	private String[] emArray(List<Estudante> listaEstudantes) {
		String[] out = new String[listaEstudantes.size()];
		int idx = 0;
		
		for (Estudante e : listaEstudantes) {
			out[idx++] = e.toString();
		}
		
		return out;
	}
	
	private Evento getEvento(int idEvento) {
		return this.eventos.get(idEvento - 1);
	}
	
	private Estudante getEstudante(String email) {
		return this.estudantes.get(email);
	}

	private void validaParametro(String param) {
		if (param == null) throw new AgendaDificilException(param);
		if ("".equals(param)) throw new AgendaDificilException(param);
	}

	private void existeEstudante(String email) {
		if (temEstudante(email)) throw new AgendaDificilException("Estudante já existe");
	}

	private boolean temEstudante(String email) {
		return this.estudantes.containsKey(email);
	}
}
