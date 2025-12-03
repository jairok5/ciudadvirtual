package ciudadvirtual;

import javax.swing.JFrame;
import javax.swing.Timer;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ventana {

    private JFrame frame;
    private Ciudad ciudad;

    public Ventana() {
        frame = new JFrame("Ciudad Virtual Inteligente");
        ciudad = new Ciudad();

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(900, 600);
        frame.add(ciudad);
        frame.setLocationRelativeTo(null); // centrar pantalla
    }

    // 👇 ESTE ES EL MÉTODO QUE LLAMAS EN Main
    public void mostrar() {
        frame.setVisible(true);

        // Timer para ir actualizando la simulación cada segundo
        Timer timer = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ciudad.actualizarSimulacion();
            }
        });
        timer.start();
    }
}
