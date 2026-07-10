package projects.ticTacToe;

import java.util.Scanner;

public class TicTacToe {
	static Scanner sc = new Scanner(System.in);
	static char player = 'x';
	static char[][] board = { { ' ', ' ', ' ' }, { ' ', ' ', ' ' }, { ' ', ' ', ' ' } };

	public static void main(String[] args) {
		System.out.println("Welcome to TIC-TAC-TOE");
		displayBoard();
		while (true) {
			System.out.println("Player " + player + ", Enter Row:");
			
			int row = sc.nextInt();
			System.out.println("Player " + player + ", Enter Column:");
			int col = sc.nextInt();
			if(!validations(row,col)) {
				continue;
			}
			board[row][col] = player;
			displayBoard();
			if (isWin()) {
				System.out.println(player + " Win The Game!!!");
				break;
			}
			if (isBoardFull()) {
				System.out.println("The Game is Draw !!!!");
				break;
			}

			player = (player == 'x') ? 'o' : 'x';
		}

	}

	static void displayBoard() {
		System.out.println("-------");
		for (char[] c1 : board) {
			for (char c : c1) {
				System.out.print(c + "|");
			}
			System.out.println();
			System.out.println("-------");
		}
	}

	static boolean isWin() {
		for (int i = 0; i < board.length; i++) {
			if (board[i][0] == player && board[i][1] == player && board[i][2] == player) {
				return true;
			}
			if (board[0][i] == player && board[1][i] == player && board[2][i] == player) {
				return true;
			}
			if (board[0][0] == player && board[1][1] == player && board[2][2] == player) {
				return true;
			}
			if (board[0][2] == player && board[1][1] == player && board[2][0] == player) {
				return true;
			}
		}
		return false;
	}

	static boolean isBoardFull() {
		for (char[] c1 : board) {
			for (char c : c1) {
				if (c == ' ') {
					return false;
				}
			}
		}
		return true;
	}
	static boolean validations(int r, int c) {
	    if (r >= 0 && r < 3 && c >= 0 && c < 3) {
	        if (board[r][c] != 'x' && board[r][c] != 'o') {
	        	
	            return true;
	        }else {
	        	System.err.println("Already that Position is Occupied !!");
	        	return false;
	        }
	    }else {
	    System.out.println("Invalid Input "+r+","+c);
	    }
	    return false;
	}

}
