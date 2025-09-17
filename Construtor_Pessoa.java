package aula08;

public class Construtor_Pessoa {
	public static void main(String[] args) {
		
		Pessoa jogador1 = new Pessoa ("Neymar", 33);
		Pessoa jogador2 = new Pessoa ("Gustavo");
		Pessoa jogador3 = new Pessoa (17);
		
		System.out.println("-- JOGADOR 1 --");
		System.out.println(jogador1.getNome() + ", " 
				+ jogador1.getIdade());
		System.out.println("\n");
		
		System.out.println("-- JOGADOR 2 --");
		System.out.println(jogador2.getNome());
		System.out.println("\n");
		
		System.out.println("-- IDADE JOGADOR 3 --");
		System.out.println(jogador3.getIdade());
	}
}
