
public abstract class Jogo {

	String nome;
	int numeroJogadores;
	int minJogadores;
	int maxJogadores;

	public Jogo (String nome, int numeroJogadores, int minJogadores, int maxJogadores) {
		this.nome = nome;
		this.numeroJogadores = numeroJogadores;
		this.minJogadores=minJogadores;
		this.maxJogadores = maxJogadores;
	}

	public abstract void iniciar();
	public abstract void exibirRegras();

	public String toString() {
		return "Nome: " + nome
				+ " Número de jogadores: " + numeroJogadores;
	}
}
