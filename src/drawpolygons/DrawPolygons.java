package drawpolygons;

/* This is now all we (can) use from the sub-package */
import drawpolygons.polygonModel.polygon.Polygon;
import drawpolygons.polygonModel.polygon.PolygonFactory;

/* By commenting out the imports above, and instead importing the adapter package,
 * we effectively switch to using the oopd_gu_chalmers.model.shapes package.
 */
//import oopd_gu_chalmers.polygonModel.adapter.*;

import javax.swing.*;
import java.awt.Graphics;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.*;
import javax.swing.Timer;

public class DrawPolygons extends JComponent implements MouseListener {
    public ArrayList<Polygon> polygons;
    public boolean direction = true;
    public int ticker = 0;
    public JFrame frame;

    public DrawPolygons() {
        polygons = new ArrayList<>(10);

        polygons.add(PolygonFactory.createSquare(50,50));
        polygons.add(PolygonFactory.createTriangle(100,100));
        polygons.add(PolygonFactory.createRectangle(50,150));
    }

    public void update() {
        ticker++;
        int value = direction ? 10 : -10;
        for (Polygon p: polygons) {
            p.updateCenter(p.getCenterX()+value, p.getCenterY()+value);
        }
        if (ticker > 10) {
            direction = !direction;
            ticker = 0;
        }
    }

    @Override
    public void paint(Graphics g) {
        for (Polygon currentPolygon : polygons) {
            currentPolygon.paint(g);
        }
    }

    static void main() {
        JFrame frame = new JFrame();
        DrawPolygons polygons = new DrawPolygons();
        polygons.frame = frame;
        polygons.addMouseListener(polygons);

        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.setBounds(30,30,300,300);
        frame.getContentPane().add(polygons);
        frame.setVisible(true);

        Timer timer = new Timer(500, e -> {
            polygons.update();
            frame.repaint();});
        timer.start();
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        polygons.add(PolygonFactory.createSquare(e.getX(),e.getY()));
        this.repaint();
    }

    @Override
    public void mousePressed(MouseEvent e) {
    }
    @Override
    public void mouseReleased(MouseEvent e) {
    }
    @Override
    public void mouseEntered(MouseEvent e) {}
    @Override
    public void mouseExited(MouseEvent e) {}
}