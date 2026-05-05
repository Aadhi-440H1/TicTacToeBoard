import java.util.Scanner;
import java.util.Random;

public class TicTacToe {

    static char[][] board = new char[3][3];
    static boolean isHumanTurn;
    static boolean gameOver = false;

    static char humanSymbol;
    static char computerSymbol;

    public static void main(String[] args) {

        initializeBoard();
        toss();

        Scanner sc = new Scanner(System.in);

        while (!gameOver) {

            printBoard();

            if (isHumanTurn) {
                System.out.print("Enter slot (1-9): ");
                int slot = sc.nextInt();

                int row = (slot - 1) / 3;
                int col = (slot - 1) % 3;

                if (isValidMove(row, col)) {
                    placeMove(row, col, humanSymbol);

                    if (hasWon(humanSymbol)) {
                        printBoard();
                        System.out.println("You win!");
                        gameOver = true;
                    } else if (isDraw()) {
                        printBoard();
                        System.out.println("Draw!");
                        gameOver = true;
                    } else {
                        isHumanTurn = false;
                    }
                } else {
                    System.out.println("Invalid move, try again.");
                }

            } else {

                computerMove();

                if (hasWon(computerSymbol)) {
                    printBoard();
                    System.out.println("Computer wins!");
                    gameOver = true;
                } else if (isDraw()) {
                    printBoard();
                    System.out.println("Draw!");
                    gameOver = true;
                } else {
                    isHumanTurn = true;
                }
            }
        }
    }

    static void initializeBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = '-';
            }
        }
    }

    static void toss() {
        Random r = new Random();
        isHumanTurn = r.nextBoolean();

        if (isHumanTurn) {
            humanSymbol = 'X';
            computerSymbol = 'O';
            System.out.println("You start (X)");
        } else {
            humanSymbol = 'O';
            computerSymbol = 'X';
            System.out.println("Computer starts (X)");
        }
    }

    static boolean isValidMove(int row, int col) {
        return row >= 0 && row < 3 && col >= 0 && col < 3 && board[row][col] == '-';
    }

    static void placeMove(int row, int col, char symbol) {
        board[row][col] = symbol;
    }

    static void computerMove() {
        Random r = new Random();

        while (true) {
            int slot = r.nextInt(9) + 1;
            int row = (slot - 1) / 3;
            int col = (slot - 1) % 3;

            if (isValidMove(row, col)) {
                placeMove(row, col, computerSymbol);
                break;
            }
        }
    }

    static boolean hasWon(char s) {

        for (int i = 0; i < 3; i++)
            if (board[i][0] == s && board[i][1] == s && board[i][2] == s)
                return true;

        for (int i = 0; i < 3; i++)
            if (board[0][i] == s && board[1][i] == s && board[2][i] == s)
                return true;

        if (board[0][0] == s && board[1][1] == s && board[2][2] == s)
            return true;

        if (board[0][2] == s && board[1][1] == s && board[2][0] == s)
            return true;

        return false;
    }

    static boolean isDraw() {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                if (board[i][j] == '-')
                    return false;
        return true;
    }

    static void printBoard() {
        System.out.println("-------------");
        for (int i = 0; i < 3; i++) {
            System.out.print("| ");
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " | ");
            }
            System.out.println();
            System.out.println("-------------");
        }
    }
}