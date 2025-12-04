import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Interfaz extends JFrame {

    private Analizador analizador = new Analizador();

    public Interfaz() {

        setTitle("Analizador de Resultados de Fútbol");
        setSize(400, 300);
        setLayout(new FlowLayout());
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        analizador.cargarCSV("results.csv");

        // Combo para seleccionar equipo
        JComboBox<String> comboEquipos = new JComboBox<>();
        for (String eq : analizador.listarEquipos()) {
            comboEquipos.addItem(eq);
        }

        // Etiquetas de estadísticas
        JLabel victorias = new JLabel("Victorias: 0");
        JLabel derrotas = new JLabel("Derrotas: 0");
        JLabel empates = new JLabel("Empates: 0");
        JLabel goles = new JLabel("Goles a favor: 0");

        // Evento al cambiar equipo
        comboEquipos.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String equipo = (String) comboEquipos.getSelectedItem();

                victorias.setText("Victorias: " + analizador.getVictorias(equipo));
                derrotas.setText("Derrotas: " + analizador.getDerrotas(equipo));
                empates.setText("Empates: " + analizador.getEmpates(equipo));
                goles.setText("Goles a favor: " + analizador.getGolesAFavor(equipo));
            }
        });

        // Agregar todo a la ventana
        add(comboEquipos);
        add(victorias);
        add(derrotas);
        add(empates);
        add(goles);
    }

    public static void main(String[] args) {
        new Interfaz().setVisible(true);
    }
}
