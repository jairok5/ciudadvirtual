package ciudadvirtual;

import java.awt.Color;

public class Evento {

    private String nombre;
    private String lugar; // "Parque", "Iglesia", "Centro", etc.
    private String hora; // solo texto: "18:00"
    private int x;
    private int y;
    private Color color;

    // CONSTRUCTOR que CIUDAD usa ahora:
    // new Evento("Fiesta", "Parque", "18:00", 600, 50);
    public Evento(String nombre, String lugar, String hora, int x, int y) {
        this.nombre = nombre;
        this.lugar = lugar;
        this.hora = hora;
        this.x = x;
        this.y = y;
        this.color = Color.RED;
    }

    // Por si en alguna parte solo usas nombre / lugar / hora
    public Evento(String nombre, String lugar, String hora) {
        this(nombre, lugar, hora, 0, 0);
    }

    // ========= GETTERS =========

    public String getNombre() {
        return nombre;
    }

    public String getLugar() {
        return lugar;
    }

    public String getHora() {
        return hora;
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
