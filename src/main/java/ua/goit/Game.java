package ua.goit;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Game {
    private static final char PLAYER_MARK = 'X';
    private static final char COMPUTER_MARK = 'O';
    private static final char EMPTY_CELL = ' ';
    private static final int BOARD_SIZE = 9;
    private static final int GRID_DIMENSION = 3;
    private static final String CREDITS_MESSAGE = "\nCreated by Shreyas Saha. Thanks for playing!";

    private final Scanner scan = new Scanner(System.in);
    private final Logger logger = Logger.getLogger(getClass().getName());
    private final Random random = new Random();
    private final char[] board = new char[BOARD_SIZE];

    public Game() {
        Arrays.fill(board, EMPTY_CELL);
    }

    public void play() {
        logger.info("Enter box number to select. Enjoy!\n");
        showBoard(new char[]{'1', '2', '3', '4', '5', '6', '7', '8', '9'});

        boolean isGameInProgress = true;

        while (isGameInProgress) {
            nextUserStep();

            if (checkPlayerWin(PLAYER_MARK)) {
                showBoard(board);
                logger.info("You won the game!" + CREDITS_MESSAGE);
                isGameInProgress = false;
            } else if (!hasAvailableMoves()) {
                showBoard(board);
                logger.info("It's a draw!" + CREDITS_MESSAGE);
                isGameInProgress = false;
            } else {
                nextComputerStep();

                if (checkPlayerWin(COMPUTER_MARK)) {
                    showBoard(board);
                    logger.info("You lost the game!" + CREDITS_MESSAGE);
                    isGameInProgress = false;
                } else {
                    showBoard(board);
                }
            }
        }
    }

    private boolean hasAvailableMoves() {
        for (char cell : board) {
            if (cell == EMPTY_CELL) {
                return true;
            }
        }
        return false;
    }

    private boolean checkPlayerWin(char player) {
        return checkHorizontalLine(player) || checkVerticalLine(player) || checkDiagonalLine(player);
    }

    private boolean checkHorizontalLine(char player) {
        for (int i = 0; i < BOARD_SIZE; i += GRID_DIMENSION) {
            if (board[i] == player && board[i + 1] == player && board[i + 2] == player) {
                return true;
            }
        }
        return false;
    }

    private boolean checkVerticalLine(char player) {
        for (int i = 0; i < GRID_DIMENSION; i++) {
            if (board[i] == player && board[i + 3] == player && board[i + 6] == player) {
                return true;
            }
        }
        return false;
    }

    private boolean checkDiagonalLine(char player) {
        return (board[0] == player && board[4] == player && board[8] == player)
                || (board[2] == player && board[4] == player && board[6] == player);
    }

    private void nextComputerStep() {
        int index;
        do {
            index = random.nextInt(BOARD_SIZE);
        } while (board[index] != EMPTY_CELL);

        board[index] = COMPUTER_MARK;
    }

    private void nextUserStep() {
        while (true) {
            if (!scan.hasNextInt()) {
                scan.next();
                logger.info("Invalid input. Please enter a number from 1 to 9.");
                continue;
            }

            int input = scan.nextInt();
            if (input < 1 || input > BOARD_SIZE) {
                logger.info("Invalid input. Enter again.");
            } else if (board[input - 1] != EMPTY_CELL) {
                logger.info("That one is already in use. Enter another.");
            } else {
                board[input - 1] = PLAYER_MARK;
                return;
            }
        }
    }

    private void showBoard(char[] currentBoard) {
        logger.log(Level.INFO, "\n\n {0} | {1} | {2} ", new Object[]{currentBoard[0], currentBoard[1], currentBoard[2]});
        logger.info("-----------");
        logger.log(Level.INFO, " {0} | {1} | {2} ", new Object[]{currentBoard[3], currentBoard[4], currentBoard[5]});
        logger.info("-----------");
        logger.log(Level.INFO, " {0} | {1} | {2} \n", new Object[]{currentBoard[6], currentBoard[7], currentBoard[8]});
    }
}
