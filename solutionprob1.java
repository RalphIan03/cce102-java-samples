import java.io.*;
import java.util.*;

public class solutionprob1 {

    static Set<String> finalBoards;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int numberOfGames = scanner.nextInt();

        for (int game = 1; game <= numberOfGames; game++) {
            char[] board = new char[9];

            for (int row = 0; row < 3; row++) {
                String line = scanner.next();

                for (int column = 0; column < 3; column++) {
                    board[row * 3 + column] = line.charAt(column);
                }
            }

            finalBoards = new HashSet<>();

            char currentPlayer = determineCurrentPlayer(board);
            search(board, currentPlayer, false);

            int xWins = 0;
            int oWins = 0;

            for (String finalBoard : finalBoards) {
                char winner = getWinner(finalBoard.toCharArray());

                if (winner == 'X') {
                    xWins++;
                } else if (winner == 'O') {
                    oWins++;
                }
            }

            System.out.printf(
                "Game %d: %d possible, %d X win, %d O win%n%n",
                game,
                finalBoards.size(),
                xWins,
                oWins
            );
        }

        scanner.close();
    }

    /**
     * Generates all legal final boards reachable from the current board.
     *
     * @param board current board
     * @param player player whose turn it is
     * @param moveMade true if at least one move has been made after the input board
     */
    static void search(char[] board, char player, boolean moveMade) {
        char winner = getWinner(board);

        // A final board must be reached after at least one additional move.
        if (winner != '_' || isFull(board)) {
            if (moveMade) {
                finalBoards.add(new String(board));
            }
            return;
        }

        char nextPlayer = (player == 'X') ? 'O' : 'X';

        for (int i = 0; i < 9; i++) {
            if (board[i] == '_') {
                board[i] = player;

                search(board, nextPlayer, true);

                // Backtrack
                board[i] = '_';
            }
        }
    }

    /**
     * Determines whose turn it is based on the number of markers.
     * X always moves first.
     */
    static char determineCurrentPlayer(char[] board) {
        int xCount = 0;
        int oCount = 0;

        for (char square : board) {
            if (square == 'X') {
                xCount++;
            } else if (square == 'O') {
                oCount++;
            }
        }

        return (xCount == oCount) ? 'X' : 'O';
    }

    static boolean isFull(char[] board) {
        for (char square : board) {
            if (square == '_') {
                return false;
            }
        }
        return true;
    }

    /**
     * Returns 'X' if X wins, 'O' if O wins, or '_' if there is no winner.
     */
    static char getWinner(char[] board) {
        int[][] winningLines = {
            {0, 1, 2}, // Rows
            {3, 4, 5},
            {6, 7, 8},

            {0, 3, 6}, // Columns
            {1, 4, 7},
            {2, 5, 8},

            {0, 4, 8}, // Diagonals
            {2, 4, 6}
        };

        for (int[] line : winningLines) {
            char first = board[line[0]];

            if (first != '_'
                    && first == board[line[1]]
                    && first == board[line[2]]) {
                return first;
            }
        }

        return '_';
    }
}