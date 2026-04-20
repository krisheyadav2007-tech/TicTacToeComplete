/**
 * Tic-Tac-Toe UC1: Initialize and Display Board
 *
 * This use case initializes a 3x3 board using a 2D array
 * and displays it as an empty grid using nested loops.
 *
 * @author Developer
 * @version 1.0
 */
public class TicTacToe {
    // 2D Array to represent the 3x3 board
    static char[][] board = new char[3][3];

    public static void main(String[] args) {
        initializeBoard();
        printBoard();
    }

    // Method to fill the board with empty dashes
    static void initializeBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = '-';
            }
        }
    }

    // Method to print the board in a clean 3x3 format
    static void printBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println(); // Moves to the next line after each row
        }
    }
}