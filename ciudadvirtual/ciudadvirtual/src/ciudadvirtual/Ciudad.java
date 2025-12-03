package ciudadvirtual;

import javax.swing.JPanel;
import java.awt.*;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;

public class Ciudad extends JPanel {

    private ArrayList<Casa> casas;
    private ArrayList<Habitante> habitantes;
    private ArrayList<Evento> eventos;
    private Random random = new Random();

    public Ciudad() {

        casas = new ArrayList<>();
        habitantes = new ArrayList<>();
        eventos = new ArrayList<>();

        // =========================
        // CONFIGURACIÓN DE CIUDAD
        // =========================
        int anchoCasa = 80;
        int altoCasa = 80;

        int separacionHorizontal = 60;
        int separacionVertical = 80;

        int inicioX = 120;
        int inicioY = 300;

        // ====== GENERAR 4 COLUMNAS Y 2 FILAS DE CASAS ======
        for (int fila = 0; fila < 2; fila++) {
            for (int col = 0; col < 4; col++) {
                int x = inicioX + col * (anchoCasa + separacionHorizontal);
                int y = inicioY + fila * (altoCasa + separacionVertical);

                casas.add(new Casa(x, y, Color.YELLOW));
            }
        }

        // =========================
        // HABITANTES EJEMPLO
        // =========================
        // ====== HABITANTES EJEMPLO ======
        habitantes.add(new Habitante("Juan", "alegre", 50, 80, 80));
        habitantes.add(new Habitante("Pedro", "timido", 280, 60, 80));
        habitantes.add(new Habitante("Luis", "agresivo", 160, 80, 80));
        habitantes.add(new Habitante("Marta", "explorador", 190, 80, 80));

        // =========================
        // EVENTOS INICIALES
        // =========================
        eventos.add(new Evento("Fiesta", "Parque", "18:00", 700, 50));
        eventos.add(new Evento("Misa", "Iglesia", "20:00", 700, 180));

        // Guardar registro inicial
        guardarCSV("Inicio del sistema");
    }

    // =========================
    // DIBUJAR TODO
    // =========================
    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        // CASAS
        for (Casa c : casas) {
            g.setColor(c.getColor());
            g.fillRect(c.getX(), c.getY(), 80, 80);
        }

        // HABITANTES
        for (Habitante h : habitantes) {
            g.setColor(Color.BLUE);
            g.fillOval(h.getX(), h.getY(), 30, 30);

            g.setColor(Color.BLACK);
            g.drawString(h.getNombre(), h.getX(), h.getY() - 5);
        }

        // EVENTOS
        for (Evento ev : eventos) {
            g.setColor(Color.RED);
            g.fillRect(ev.getX(), ev.getY(), 80, 80);

            g.setColor(Color.BLACK);
            g.drawString(ev.getNombre() + " - " + ev.getHora(), ev.getX(), ev.getY() - 5);
        }

        realizarInteracciones();
    }

    // =========================
    // INTERACCIONES EMERGENTES
    // =========================
    private void realizarInteracciones() {

        for (Habitante h : habitantes) {

            // 🔹 Si tiene hambre → va al comercio
            if (h.getHambre() > 70) {
                h.setEstado("Buscando comida");
                guardarCSV(h.getNombre() + " fue al comercio por comida");
            }

            // 🔹 Si no ha socializado → va al parque
            if (!h.haSocializadoHoy()) {
                h.setEstado("Buscando socializar");
            }

            // 🔹 Si energía baja → regresa a su casa
            if (h.getEnergia() < 30) {
                h.setEstado("Regresando a casa");
                guardarCSV(h.getNombre() + " regresó a casa por baja energía");
            }
        }

        // INTERACCIÓN ENTRE PARES
        for (int i = 0; i < habitantes.size(); i++) {
            for (int j = i + 1; j < habitantes.size(); j++) {

                Habitante a = habitantes.get(i);
                Habitante b = habitantes.get(j);

                if (distancia(a, b) < 50) {

                    // ALEGRÍA
                    if (a.getPersonalidad().equals("alegre") &&
                            b.getPersonalidad().equals("alegre")) {

                        a.subirAnimo(10);
                        b.subirAnimo(10);
                        guardarCSV("Encuentro feliz entre " + a.getNombre() + " y " + b.getNombre());
                    }

                    // AGRESIVO ASUSTA A TÍMIDO
                    if (a.getPersonalidad().equals("agresivo") && b.getPersonalidad().equals("tímido")) {
                        b.huir();
                        guardarCSV(b.getNombre() + " huyó de " + a.getNombre());
                    }
                    if (b.getPersonalidad().equals("agresivo") && a.getPersonalidad().equals("tímido")) {
                        a.huir();
                        guardarCSV(a.getNombre() + " huyó de " + b.getNombre());
                    }
                }
            }
        }
    }

    // ============================
    // ACTUALIZAR SIMULACIÓN
    // ============================
    public void actualizarSimulacion() {

        // Ejemplo sencillo de “ciclo”:
        // sube hambre y baja energía un poco a todos
        for (Habitante h : habitantes) {
            h.subirHambre(5);
            h.bajarEnergia(3);
            h.setHaSocializadoHoy(false); // nuevo ciclo
        }

        // Aplica las reglas de interacción (alegres, agresivo/tímido, etc.)
        realizarInteracciones();

        // Vuelve a dibujar la ciudad
        repaint();
    }

    // =========================
    // GUARDAR EN CSV
    // =========================
    private void guardarCSV(String mensaje) {
        try (FileWriter fw = new FileWriter("historial.csv", true)) {
            fw.append(mensaje + "\n");
        } catch (IOException e) {
        }
    }

    private double distancia(Habitante h1, Habitante h2) {
        return Math.sqrt(Math.pow(h1.getX() - h2.getX(), 2) +
                Math.pow(h1.getY() - h2.getY(), 2));
    }
}
