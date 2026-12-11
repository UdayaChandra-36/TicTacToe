package minigame;

import java.util.Scanner;

public class TicTacToe {

	static char[][] board = new char[3][3];
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {

		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				board[i][j] = '-';
			}
		}

		char player = 'X';
		boolean gameOver = false;
		int moves = 0;

		System.out.println("Welcome to Tic Tac Toe Game using Array !!");
		printBoard();

		while (!gameOver && moves < 9) {
			System.out.println("\nPlayer " + player + " Turn - Enter row and column : ");
			int row = sc.nextInt();
			int col = sc.nextInt();

			if (row < 0 || row > 2 || col < 0 || col > 2) {
				System.out.println("Invalid! Enter 0 to 2 only");
				continue;
			}
			if (board[row][col] != '-') {
				System.out.println("Box already filled! Try again");
				continue;
			}

			board[row][col] = player;
			moves++;
			printBoard();

			if (checkWinner(player)) {
				System.out.println("Player " + player + " Wins !! 🎉");
				gameOver = true;
			} else if (moves == 9) {
				System.out.println("Match Draw !!");
				gameOver = true;
			}

			if (player == 'X')
				player = 'O';
			else
				player = 'X';
		}
	}

	public static void printBoard() {
		System.out.println("\n--- Current Array Board ---");
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				System.out.print(board[i][j] + " ");
			}
			System.out.println();
		}
	}

	public static boolean checkWinner(char p) {
		//Check Rows - board[0][0] == board[0][1] == board[0][2]
		for (int i = 0; i < 3; i++) {
			if (board[i][0] == p && board[i][1] == p && board[i][2] == p)
				return true;
		}

		for (int j = 0; j < 3; j++) {
			if (board[0][j] == p && board[1][j] == p && board[2][j] == p)
				return true;
		}

		if (board[0][0] == p && board[1][1] == p && board[2][2] == p)
			return true;
		if (board[0][2] == p && board[1][1] == p && board[2][0] == p)
			return true;
		return false;
	}
}