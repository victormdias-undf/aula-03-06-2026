
public class Principal {

	public static void main(String[] args) {
		System.out.println("Jogo de Tabuleiro");
		Jogo jogoTabuleiro = new JogoTabuleiro("Banco Imobiliário", 3, 2, 6, "Quadrado");
		jogoTabuleiro.iniciar();
		jogoTabuleiro.exibirRegras();

		System.out.println("Jogo de Cartas");
		Jogo jogoCarta = new JogoCartas("Poker", 4, 2, 6, "Padrão");
		jogoCarta.iniciar();
		jogoCarta.exibirRegras();
	}

}
