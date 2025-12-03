package ciudadvirtual;

import java.time.LocalDateTime;

/**
 * Guarda lo que hizo el habitante en un ciclo.
 */
public class RegistroHistorial {
    private LocalDateTime momento;
    private String accion;
    private String lugar;
    private int energia;
    private int hambre;
    private int animo;
    private int socializacion;

    public RegistroHistorial(LocalDateTime momento, String accion, String lugar,
            int energia, int hambre, int animo, int socializacion) {
        this.momento = momento;
        this.accion = accion;
        this.lugar = lugar;
        this.energia = energia;
        this.hambre = hambre;
        this.animo = animo;
        this.socializacion = socializacion;
    }

    public LocalDateTime getMomento() {
        return momento;
    }

    public String getAccion() {
        return accion;
    }

    public String getLugar() {
        return lugar;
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

    public int getSocializacion() {
        return socializacion;
    }
}
