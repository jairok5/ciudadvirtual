package ciudadvirtual;

import java.util.ArrayList;

public class Habitante {

    private String nombre;
    private String personalidad; // alegre, tímido, agresivo, explorador…

    // Posición en la ciudad (para dibujarlo)
    private int x;
    private int y;

    // Estados emocionales / físicos (0–100)
    private int energia;
    private int hambre;
    private int animo;

    // Otros datos
    private boolean socializadoHoy;
    private String estado; // Texto del estado actual
    private ArrayList<String> inventario;

    // 👇 ESTE CONSTRUCTOR ES EL QUE PIDE CIUDAD.JAVA
    // new Habitante("Juan", "alegre", 100, 80, 80);
    public Habitante(String nombre, String personalidad,
            int x, int y, int energiaInicial) {
        this.nombre = nombre;
        this.personalidad = personalidad;
        this.x = x;
        this.y = y;
        this.energia = energiaInicial;
        this.hambre = 20;
        this.animo = 70;
        this.socializadoHoy = false;
        this.estado = "Normal";
        this.inventario = new ArrayList<>();
    }

    // ================== GETTERS ==================

    public String getNombre() {
        return nombre;
    }

    public String getPersonalidad() {
        return personalidad;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getEnergia() {
        return energia;
    }

    public int getHambre() {
        return hambre;
    }

    public int getAnimo() {
        return animo;
    }

    public String getEstado() {
        return estado;
    }

    public boolean haSocializadoHoy() {
        return socializadoHoy;
    }

    // ================== SETTERS ==================

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }

    public void setEnergia(int energia) {
        this.energia = limitar(energia);
    }

    public void setHambre(int hambre) {
        this.hambre = limitar(hambre);
    }

    public void setAnimo(int animo) {
        this.animo = limitar(animo);
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public void setHaSocializadoHoy(boolean socializadoHoy) {
        this.socializadoHoy = socializadoHoy;
    }

    // ================== ACCIONES ==================

    public void subirAnimo(int delta) {
        setAnimo(this.animo + delta);
    }

    public void bajarAnimo(int delta) {
        setAnimo(this.animo - delta);
    }

    public void subirEnergia(int delta) {
        setEnergia(this.energia + delta);
    }

    public void bajarEnergia(int delta) {
        setEnergia(this.energia - delta);
    }

    public void subirHambre(int delta) {
        setHambre(this.hambre + delta);
    }

    public void bajarHambre(int delta) {
        setHambre(this.hambre - delta);
    }

    // Cuando un tímido huye de un agresivo
    public void huir() {
        this.x -= 40; // se mueve un poco para “alejarse”
        this.y -= 20;
        this.estado = "Huyendo";
    }

    // ================== UTILIDAD ==================

    private int limitar(int valor) {
        if (valor < 0)
            return 0;
        if (valor > 100)
            return 100;
        return valor;
    }
}
