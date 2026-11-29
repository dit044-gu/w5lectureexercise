package drawpolygons.polygonModel.polygon;

import java.awt.*;

class Rectangle extends AbstractPolygon {
    Rectangle(int x, int y) {
        super(x,y);
    }

    public void paint(Graphics g){
        g.drawRect(getCenterX() -20, getCenterY() -10, 40, 20);
    }
}
