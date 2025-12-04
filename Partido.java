public class Partido {

    private String equipoLocal;
    private String equipoVisitante;
    private int golesLocal;
    private int golesVisitante;

    public Partido(String local, String visitante, int gl, int gv) {
        this.equipoLocal = local;
        this.equipoVisitante = visitante;
        this.golesLocal = gl;
        this.golesVisitante = gv;
    }

    public String getEquipoLocal() { return equipoLocal; }
    public String getEquipoVisitante() { return equipoVisitante; }
    public int getGolesLocal() { return golesLocal; }
    public int getGolesVisitante() { return golesVisitante; }
}
