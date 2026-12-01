import java.util.Scanner;

public class TicTacToe {
    private static String[][] board = new String[3][3];

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String player1 = "X";
        String player2 = "O";
        int p1row;
        int p1col;
        int p2row;
        int p2col;
        boolean player1Valid;
        boolean player2Valid;
        boolean gameOver;
        boolean playAgain;

        System.out.println("Welcome to Tic-Tac-Toe!");

        do {
            clearBoard();
            gameOver = false;

            do {
                System.out.println("\nPlayer 1:");
                do {
                    p1row = InputHelper.getRangedInt(scan, "Enter your move row.", 1, 3) - 1;
                    p1col = InputHelper.getRangedInt(scan, "Enter your move column", 1, 3) - 1;
                    player1Valid = isValidMove(p1row, p1col);
                    if (!player1Valid) {
                        System.out.println("Sorry, that spot is already taken.");
                    }
                } while (!player1Valid);

                board[p1row][p1col] = player1;
                displayBoard();

                if (isWin(player1)) {
                    System.out.println("Player 1 Wins!");
                    gameOver = true;
                } else if (isTie(player1, player2)) {
                    System.out.println("Tie game!");
                    gameOver = true;
                }

                if (!gameOver) {
                    System.out.println("\nPlayer 2:");
                    do {
                        p2row = InputHelper.getRangedInt(scan, "Enter your move row.", 1, 3) - 1;
                        p2col = InputHelper.getRangedInt(scan, "Enter your move column.", 1, 3) - 1;
                        player2Valid = isValidMove(p2row, p2col);
                        if (!player2Valid) {
                            System.out.println("Sorry, that spot is already taken.");
                        }
                    } while (!player2Valid);

                    board[p2row][p2col] = player2;
                    displayBoard();

                    if (isWin(player2)) {
                        System.out.println("Player 2 Wins!");
                        gameOver = true;
                    } else if (isTie(player1, player2)) {
                        System.out.println("Tie game!");
                        gameOver = true;
                    }
                }
            } while (!gameOver);

            playAgain = InputHelper.getYNConfirm(scan, "\nWould you like to play again?");
        } while (playAgain);
    }

    private static void clearBoard() {
        for (int r = 0; r < board.length; r++) {
            for (int c = 0; c < board[r].length; c++) {
                board[r][c] = "-";
            }
        }
    }

    private static void displayBoard() {
        System.out.println();
        for (int r = 0; r < board.length; r++) {
            for (int c = 0; c < board[r].length; c++) {
                System.out.print(board[r][c] + " ");
            }
            System.out.println();
        }
    }

    private static boolean isValidMove(int row, int col) {
        return board[row][col].equals("-");
    }

    private static boolean isWin(String player) {
        return isColWin(player) || isRowWin(player) || isDiagonalWin(player);
    }

    private static boolean isColWin(String player) {
        for (int c = 0; c < board.length; c++) {
            if (board[0][c].equals(player) &&
                    board[1][c].equals(player) &&
                    board[2][c].equals(player)) {
                return true;
            }
        }
        return false;
    }

    private static boolean isRowWin(String player) {
        for (int r = 0; r < board.length; r++) {
            if (board[r][0].equals(player) &&
                    board[r][1].equals(player) &&
                    board[r][2].equals(player)) {
                return true;
            }
        }
        return false;
    }

    private static boolean isDiagonalWin(String player) {
        if (board[0][0].equals(player) &&
                board[1][1].equals(player) &&
                board[2][2].equals(player)) {
            return true;
        }
        if (board[0][2].equals(player) &&
                board[1][1].equals(player) &&
                board[2][0].equals(player)) {
            return true;
        }
        return false;
    }

    private static boolean isTie(String player1, String player2) {
        if (isWin(player1) || isWin(player2)) {
            return false;
        }
        for (int r = 0; r < board.length; r++) {
            for (int c = 0; c < board[r].length; c++) {
                if (board[r][c].equals("-")) {
                    return false;
                }
            }
        }
        return true;
    }
}
