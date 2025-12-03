package ciudadvirtual;

import java.awt.Color;

public class Casa {
    private int x;
    private int y;
    private Color color;

    public Casa(int x, int y, Color color) {
        this.x = x;
        this.y = y;
        this.color = color;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public Color getColor() {
        return color;
    }
}
