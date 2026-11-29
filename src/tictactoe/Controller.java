package tictactoe;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class Controller extends MouseAdapter {
    private Model model;
    private View view; // TODO this should not be here

    public Controller(Model model, View view) {
        this.model = model;
        this.view = view;
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        int x = e.getX() / View.SQUARE_SIZE;
        int y = e.getY() / View.SQUARE_SIZE;
        model.makeMove(x,y);
        view.repaint(); // TODO this should not be here
    }
}
