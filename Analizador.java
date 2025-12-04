import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;

public class Analizador {

    private ArrayList<Partido> partidos = new ArrayList<>();

    // Leer el archivo CSV
    public void cargarCSV(String archivo) {
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            br.readLine(); // saltar encabezado

            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(",");

                String local = datos[0];
                String visitante = datos[1];
                int gl = Integer.parseInt(datos[2]);
                int gv = Integer.parseInt(datos[3]);

                partidos.add(new Partido(local, visitante, gl, gv));
            }

        } catch (Exception e) {
            System.out.println("Error leyendo CSV: " + e.getMessage());
        }
    }

    public ArrayList<String> listarEquipos() {
        ArrayList<String> lista = new ArrayList<>();
        for (Partido p : partidos) {
            if (!lista.contains(p.getEquipoLocal()))
                lista.add(p.getEquipoLocal());
            if (!lista.contains(p.getEquipoVisitante()))
                lista.add(p.getEquipoVisitante());
        }
        return lista;
    }

    public int getVictorias(String equipo) {
        int cont = 0;
        for (Partido p : partidos) {
            if (p.getEquipoLocal().equals(equipo) && p.getGolesLocal() > p.getGolesVisitante())
                cont++;
            if (p.getEquipoVisitante().equals(equipo) && p.getGolesVisitante() > p.getGolesLocal())
                cont++;
        }
        return cont;
    }

    public int getDerrotas(String equipo) {
        int cont = 0;
        for (Partido p : partidos) {
            if (p.getEquipoLocal().equals(equipo) && p.getGolesLocal() < p.getGolesVisitante())
                cont++;
            if (p.getEquipoVisitante().equals(equipo) && p.getGolesVisitante() < p.getGolesLocal())
                cont++;
        }
        return cont;
    }

    public int getEmpates(String equipo) {
        int cont = 0;
        for (Partido p : partidos) {
            if (p.getEquipoLocal().equals(equipo) || p.getEquipoVisitante().equals(equipo)) {
                if (p.getGolesLocal() == p.getGolesVisitante())
                    cont++;
            }
        }
        return cont;
    }

    public int getGolesAFavor(String equipo) {
        int cont = 0;
        for (Partido p : partidos) {
            if (p.getEquipoLocal().equals(equipo))
                cont += p.getGolesLocal();
            if (p.getEquipoVisitante().equals(equipo))
                cont += p.getGolesVisitante();
        }
        return cont;
    }
}

