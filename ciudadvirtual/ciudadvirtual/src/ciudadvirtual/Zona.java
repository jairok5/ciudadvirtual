package ciudadvirtual;

import java.awt.Color;
import java.awt.Rectangle;

public class Zona {

    public enum Tipo {
        CASA,
        CALLE,
        PARQUE,
        COMERCIO,
        CENTRO_COMUNITARIO
    }

    private int x;
    private int y;
    private int ancho;
    private int alto;
    private Color color;
    private Tipo tipo;

    public Zona(int x, int y, int ancho, int alto, Color color, Tipo tipo) {
        this.x = x;
        this.y = y;
        this.ancho = ancho;
        this.alto = alto;
        this.color = color;
        this.tipo = tipo;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getAncho() {
        return ancho;
    }

    public int getAlto() {
        return alto;
    }

    public Color getColor() {
        return color;
    }

    public Tipo getTipo() {
        return tipo;
    }

    public Rectangle getRect() {
        return new Rectangle(x, y, ancho, alto);
    }
}
