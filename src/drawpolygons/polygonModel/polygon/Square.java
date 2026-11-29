package drawpolygons.polygonModel.polygon;

import java.awt.*;

class Square extends AbstractPolygon {
    Square(int x, int y) {
        super(x,y);
    }

   @Override
    public void paint(Graphics g) {
        g.drawRect(getCenterX() - 10, getCenterY() - 10, 20, 20);
    }
}
