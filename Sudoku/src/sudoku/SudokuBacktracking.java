package sudoku;

import java.util.Iterator;

public class SudokuBacktracking {

	/**
	 * ENTRADA
	 * 
	 * Dado um tabuleiro parcialmente preenchido de tamanho n^2 x n^2, onde: - Cada
	 * célula contém um símbolo de {1,2,…,n^2} ou está vazia. - O tabuleiro é
	 * dividido em n^2 blocos, cada um do tamanho n x n
	 * 
	 * PROBLEMA
	 * 
	 * Existe um preenchimento das células vazias com símbolos 1..n^2 tal que: 1 -
	 * Cada linha contenha todos os símbolos 1..n^2 sem repetição; 2 - Cada coluna
	 * contenha todos os símbolos 1..n^2 sem repetição; 3 - Cada bloco n x n
	 * contenha todos os símbolos 1..n^2 sem repetição
	 * 
	 * Se sim → a instância é aceita. Se não → rejeitada.
	 * 
	 */

	private final static int n = 2;

	private final static int tamanho = n * n;

	private static int[][] tabuleiro = { 
			 {1, 0, 0, 4},
			 {0, 0, 1, 0},
			 {0, 1, 0, 0},
			 {2, 0, 0, 1} };

	public static void main(String[] args) {
		System.out.println("Tabuleiro Inicial");
		imprimirTabuleiro(tabuleiro);
		System.out.println("Buscando solução \n");
		if (resolveSudoku(tabuleiro)) {
			System.out.println("Sudoku resolvido:");
			imprimirTabuleiro(tabuleiro);
		} else {
			System.out.println("Não existe solução!");
		}
	}

	private static boolean resolveSudoku(int[][] tabuleiro) {
		
		for (int linha = 0; linha < tamanho; linha++) {
			for (int coluna = 0; coluna < tamanho; coluna++) {

				// verifica se a célula do tabuleiro possui valor
				if (tabuleiro[linha][coluna] == 0) {

					// cria os cenários de solução e faz a verificação se são válidas
					for (int valor = 1; valor <= tamanho; valor++) {
						
						if (isSudokuValido(tabuleiro, linha, coluna, valor)) {
							
							tabuleiro[linha][coluna] = valor;
							
							System.out.println("Solução parcial válida, Tabuleiro[" + (linha + 1) + "][" + (coluna + 1) + "] = " + valor);
							imprimirTabuleiro(tabuleiro);

							if (resolveSudoku(tabuleiro)) {
								return true; // Sudoku resolvido
							}
							
							System.out.println("Testando novos valores, Tabuleiro[" + (linha + 1) + "][" + (coluna + 1) + "] = " + valor);
							imprimirTabuleiro(tabuleiro);
							tabuleiro[linha][coluna] = 0;
						} else {
							
							System.out.println("Valor inválido, Tabuleiro[" + (linha + 1) + "][" + (coluna + 1) + "] = " + valor);
							imprimirTabuleiro(tabuleiro);
						}
					}
					
					return false; // Nenhuma solução possível
				}
			}
		}

		return true;
	}

	private static boolean isSudokuValido(int[][] tabuleiro, int linha, int coluna, int valor) {

		// verifica linha
		for (int col = 0; col < tamanho; col++) {
			if (tabuleiro[linha][col] == valor) {
				return false;
			}
		}

		// verifica coluna
		for (int lin = 0; lin < tamanho; lin++) {
			if (tabuleiro[lin][coluna] == valor) {
				return false;
			}
		}

		// verifica bloco
		int inicioLinhaBloco = linha - (linha % n);
		int inicioColunaBloco = coluna - (coluna % n);

		for (int linhaBloco = inicioLinhaBloco; linhaBloco < inicioLinhaBloco + n; linhaBloco++) {
			for (int colunaBloco = inicioColunaBloco; colunaBloco < inicioColunaBloco + n; colunaBloco++) {
				if (tabuleiro[linhaBloco][colunaBloco] == valor) {
					return false;
				}
			}
		}

		return true;
	}

	public static void imprimirTabuleiro(int[][] tabuleiro) {
		int tamanho = tabuleiro.length;
		int n = (int) Math.sqrt(tamanho);

		StringBuilder sb = new StringBuilder();

		for (int linha = 0; linha < tamanho; linha++) {

			for (int coluna = 0; coluna < tamanho; coluna++) {

				int valor = tabuleiro[linha][coluna];
				sb.append(valor == 0 ? ". " : valor + " ");

				// Separador vertical entre blocos
				if ((coluna + 1) % n == 0 && coluna + 1 < tamanho) {
					sb.append("| ");
				}
			}

			sb.append("\n");

			// Separador horizontal entre blocos
			if ((linha + 1) % n == 0 && linha + 1 < tamanho) {
				for (int i = 0; i < tamanho + n - 1; i++) {
					sb.append("--");
				}
				sb.append("\n");
			}
		}

		System.out.println(sb.toString());
	}

}
