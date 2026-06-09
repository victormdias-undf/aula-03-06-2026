
import java.util.Random;

public class JogoTabuleiro extends Jogo {
	private String tipoTabuleiro;
	
	public JogoTabuleiro(String nome, int numeroJogadores, int minJogadores, int maxJogadores, String tipoTabuleiro) {
		super(nome, numeroJogadores, minJogadores, maxJogadores);
		this.tipoTabuleiro = tipoTabuleiro;
	}
	
	@Override
	public void iniciar() {
		System.out.println("Jogo de tabuleiro: " + super.nome);
		if (numeroJogadores < minJogadores || numeroJogadores > maxJogadores) {
			System.out.println("Quantidade de jogadores inválida. O jogo de tabuleiro aceita de " + minJogadores + " a " + maxJogadores + " jogadores.");
			return;
		}
		int[] posicoes = new int[numeroJogadores];
		Random random = new Random();
		int rodada = 0;
		int alvo = 20;
		int vencedor = -1;
		
		while (vencedor == -1) {
			rodada++;
			System.out.println("Rodada " + rodada + ":");
			for (int i = 0; i < numeroJogadores; i++) {
				int dado = random.nextInt(6) + 1;
				posicoes[i] += dado;
				System.out.println("  Jogador " + (i + 1) + " recebeu " + dado + " e agora está na posição " + posicoes[i]);
				if (posicoes[i] >= alvo && vencedor == -1) {
					vencedor = i + 1;
				}
			}
			System.out.println();
		}
		System.out.println("Vencedor do jogo de tabuleiro: Jogador " + vencedor);
		System.out.println("Total de rodadas realizadas: " + rodada + "\n");
	}
	
	@Override
	public void exibirRegras() {
		System.out.println("Cada jogador deve mover suas peças no tabuleiro.");
	}
	
	@Override
	public String toString() {
		return super.toString() + " Tipo tabuleiro: " + tipoTabuleiro;
	}
}
