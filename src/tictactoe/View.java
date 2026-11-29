package tictactoe;

import javax.swing.*;
import java.awt.*;

public class View extends JPanel {
    private Model model;
    public static final int SQUARE_SIZE = 50;

    public View(Model model) {
        this.model = model;
        int boardSize = SQUARE_SIZE * model.getBoardSize();
        setPreferredSize(new Dimension(boardSize, boardSize));
    }

    @Override
    protected void paintComponent(Graphics g) {
        for (int i = 0; i < model.getBoardSize(); i++) {
            for (int j = 0; j < model.getBoardSize(); j++) {
                g.setColor(Color.BLACK);
                g.drawRect(i * SQUARE_SIZE, j * SQUARE_SIZE,
                        SQUARE_SIZE, SQUARE_SIZE);
                switch(model.getSquare(i,j)) {
                    case NOUGHT -> {
                        g.setColor(Color.RED);
                        g.drawOval(i * SQUARE_SIZE, j * SQUARE_SIZE,
                                SQUARE_SIZE, SQUARE_SIZE);
                    }
                    case CROSS -> {
                        g.setColor(Color.BLUE);
                        g.drawLine(i * SQUARE_SIZE, j * SQUARE_SIZE,
                                (i+1)*SQUARE_SIZE, (j+1)*SQUARE_SIZE);
                        g.drawLine(i * SQUARE_SIZE, (j+1) * SQUARE_SIZE,
                                (i+1)*SQUARE_SIZE, j*SQUARE_SIZE);
                    }
                    case EMPTY -> {}
                }
            }
        }
    }
}
