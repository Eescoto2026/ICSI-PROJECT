package package2;

import java.util.Scanner;
import java.util.Random;

public class TicTacToe {
	
static char [] board = {'1', '2', '3', '4', '5', '6', '7', '8', '9'};
	
	static int playerWins = 0;
	static int computerWins = 0;
	static int draws = 0;
	
	static Scanner scanner = new Scanner(System.in);
	
	static Random random = new Random();

	public static void main(String[] args) {
		
		System.out.println("welcome to a game of Tic Tac Toe");
		System.out.println("you are X and the computer is 0");
		System.out.println("Best out of 3 rounds Wins");
		System.out.println("--------------------------------------");
		
		for (int round = 1; round <= 3; round++) {
			
			System.out.println("\n========= Round " + round + " ========");
			
			resetBoard();
			
			String result = playOneRound();
			
			if (result .equals("player")) {
				playerWins++;
				System.out.println("you won this round");
			}else if (result .equals("computer")) {
				computerWins++;
				System.out.println("co mputer wins this round");
			}else {
				draws++;
				System.out.println("this round was a draw");
			}
			
			System.out.println("\n-- Score after round " + round + "--");
			System.out.println("your wins: " + playerWins);
			System.out.println("Computer wins: " + computerWins);
			System.out.println("Draws: " + draws);
		}
		
		System.out.println("\n=========================");
		System.out.println("	Final Results	");
		System.out.println("===========================");
		System.out.println("your total wins: " + playerWins);
		System.out.println("computer total wins: " + computerWins);
		System.out.println("total draws: " + draws);
		System.out.println("---------------------------");
		
		if (playerWins > computerWins) {
			System.out.println("you are the final winner");
		}else if (computerWins > playerWins) {
			System.out.println(" the computer is the final winner");
		}else {
			System.out.println("it's and overall draw");
		}
		
		scanner.close();
	}
	
	public static String playOneRound() {
		
		for (int turn = 1; turn <= 9; turn++) {
		
		printBoard();
		
		if (turn % 2 != 0) {
			System.out.println("your turn. Pick a number between (1-9): ");
			playerTurn();
		}else {
			System.out.println("computers turn");
			computerTurn();
		}
		
		if (checkWinner('X')) {
			printBoard();
			return "player";
			
		}
		
		if (checkWinner('0')) {
			printBoard();
			return "computer";
		}
		
	}
	
	printBoard();
	return "draw";
	
}

public static void playerTurn() {
	
	int spot = 0;
	boolean validMove = false;
	
	while (validMove == false) {
		try {
			spot = Integer.parseInt(scanner.nextLine().trim());
		}catch ( Exception e) {
			System.out.println("plaese type a number between 1 and 9: ");
			continue;
		}
		
		if (spot < 1 || spot > 9) {
			System.out.println("that number is not on the board. try again: ");
			continue;
		}
		
		if (board[spot - 1] == 'X' || board[spot - 1] == '0') {
			System.out.println(" that spot is already taken. try again: ");
			continue;
		}
		
		validMove = true;
		
	}
	
	board[spot - 1] = 'X';
}

public static void computerTurn() {
	
	int spot;
	
	do {
		spot = random.nextInt(9);
	
	}while (board[spot] == 'X' || board[spot] == '0');
	
	board[spot] = '0';
	System.out.println("computer picked spot " + (spot +1));

}

public static boolean checkWinner (char symbol) {
	
	if (board[0] == symbol && board[1] == symbol && board[2] == symbol) {
		return true;
	}
	if (board[3] == symbol && board[4] == symbol && board[5] == symbol) {
		return true;
	}
	if (board[6] == symbol && board[7] == symbol && board[8] == symbol) {
		return true;
	}
	if (board[0] == symbol && board[3] == symbol && board[6] == symbol) {
		return true;
		
	}
	if (board[1] == symbol && board[4] == symbol && board[7] == symbol) {
		return true;
		
	}
	if (board[2] == symbol && board[5] == symbol && board[8] == symbol) {
		return true;
	}
	if (board[0] == symbol && board[4] == symbol && board[8] == symbol) {
		return true;
	}
	if (board[2] == symbol && board[4] == symbol && board[6] == symbol) {
		return true;
	}
	return false;
	
}

public static void printBoard() {
	System.out.println();
	
	System.out.println(" " + board[0] + " | " + board[1] + " | " + board[2]);
	System.out.println("---|---|---");
	System.out.println(" " + board[3] + " | " + board[4] + " | " + board[5]);
	System.out.println("---|---|---");
	System.out.println(" " + board[6] + " | " + board[7] + " | " + board[8]);
	System.out.println();
}

public static void resetBoard() {
	board[0] = '1';
	board[1] = '2';
	board[2] = '3';
	board[3] = '4';
	board[4] = '5';
	board[5] = '6';
	board[6] = '7';
	board[7] = '8';
	board[8] = '9';
}
}

