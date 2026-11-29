package tictactoe;

import static tictactoe.Square.*;

public class Model {
    private Square[][] board;
    private boolean crossTurn;

    public Model(int boardSize) {
        this.crossTurn = false;
        board = new Square[boardSize][boardSize];

        for (int i = 0; i < boardSize; i++) {
            for (int j = 0; j < boardSize; j++) {
                board[i][j] = EMPTY;
            }
        }
    }

    public int getBoardSize() {
        return board.length;
    }

    private boolean inBounds(int x, int y) {
        return 0 <= x && x < getBoardSize() &&
                0 <= y && y < getBoardSize();
    }

    public Square getSquare(int x, int y) {
        if(!inBounds(x,y))
            return EMPTY;
        return board[x][y];
    }

    public void makeMove(int x, int y) {
        if(!inBounds(x,y))
            return;
        if(board[x][y] != EMPTY)
            return;
        board[x][y] = crossTurn ? CROSS : NOUGHT;
        crossTurn = !crossTurn;
    }
}
