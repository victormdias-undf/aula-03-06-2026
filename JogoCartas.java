
import java.util.Random;

public class JogoCartas extends Jogo {
	
	private String tipoBaralho;
	
	public JogoCartas(String nome, int numeroJogadores, int minJogadores, int maxJogadores, String tipoBaralho) {
		super(nome, numeroJogadores, minJogadores, maxJogadores);
		this.tipoBaralho = tipoBaralho;
	}
	
	@Override
	public void iniciar() {
		System.out.println("Jogo de Cartas: " + super.nome);
		
		if (numeroJogadores < minJogadores || numeroJogadores > maxJogadores) {
			System.out.println("Quantidade de jogadores inválida. O jogo de cartas aceita de " + minJogadores + " a " + maxJogadores + " jogadores.");
			return;
		}
		int totalCartas = 52;
		int cartasPorJogador = totalCartas / numeroJogadores;
		int cartasRestantes = totalCartas % numeroJogadores;
		System.out.println("Distribuindo cartas para " + numeroJogadores + " jogadores...");
		for (int i = 1; i <= numeroJogadores; i++) {
			System.out.println("Jogador " + i + " recebeu " + cartasPorJogador + " cartas.");
		}
		System.out.println("Cartas restantes no baralho: " + cartasRestantes);
		Random random = new Random();
		int vencedor = random.nextInt(numeroJogadores) + 1;
		System.out.println("Vencedor da rodada: Jogador " + vencedor + "\n");
	}
	
	@Override
	public void exibirRegras() {
		System.out.println("Cada jogador deve jogar uma carta por vez.");
	}
	
	@Override
	public String toString() {
		return super.toString()+
				" Tipo baralho: " + tipoBaralho;
	}
}
