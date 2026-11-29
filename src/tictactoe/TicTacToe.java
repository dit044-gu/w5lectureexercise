package tictactoe;

import javax.swing.*;

public class TicTacToe {
    void main() {
        Model m = new Model(10);
        View v = new View(m);
        Controller c = new Controller(m, v);
        v.addMouseListener(c);

        JFrame frame = new JFrame("Tic tac toe");
        frame.add(v);
        frame.pack();
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
