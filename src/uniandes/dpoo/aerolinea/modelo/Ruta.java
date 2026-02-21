package uniandes.dpoo.aerolinea.modelo;

/**
 * Esta clase tiene la información de una ruta entre dos aeropuertos que cubre una aerolínea.
 */
public class Ruta
{
    // Atributos según el UML
    private String horaSalida;
    private String horaLlegada;
    private String codigoRuta;
    private int distancia;
    private Aeropuerto origen;
    private Aeropuerto destino;

    // Constructor
    public Ruta(Aeropuerto origen, Aeropuerto destino, String horaSalida, String horaLlegada, String codigoRuta, int distancia) {
        this.origen = origen;
        this.destino = destino;
        this.horaSalida = horaSalida;
        this.horaLlegada = horaLlegada;
        this.codigoRuta = codigoRuta;
        this.distancia = distancia;
    }

    // Métodos Getter
    public String getCodigoRuta() {
        return codigoRuta;
    }

    public int getDistancia() {
        return distancia;
    }

    public Aeropuerto getOrigen() {
        return origen;
    }

    public Aeropuerto getDestino() {
        return destino;
    }

    public String getHoraSalida() {
        return horaSalida;
    }

    public String getHoraLlegada() {
        return horaLlegada;
    }

    /**
     * Calcula la duración del vuelo basándose en las horas de salida y llegada.
     */
    public int getDuracion() {
        int minutosSalida = (getHoras(horaSalida) * 60) + getMinutos(horaSalida);
        int minutosLlegada = (getHoras(horaLlegada) * 60) + getMinutos(horaLlegada);
        
        // Manejo de vuelos que llegan al día siguiente
        if (minutosLlegada < minutosSalida) {
            minutosLlegada += 24 * 60;
        }
        return minutosLlegada - minutosSalida;
    }

    public static int getMinutos( String horaCompleta )
    {
        return Integer.parseInt( horaCompleta ) % 100;
    }

    public static int getHoras( String horaCompleta )
    {
        return Integer.parseInt( horaCompleta ) / 100;
    }
}