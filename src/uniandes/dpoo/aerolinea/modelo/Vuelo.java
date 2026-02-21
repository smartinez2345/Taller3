package uniandes.dpoo.aerolinea.modelo;

import java.util.Collection;
import java.util.Map;
import uniandes.dpoo.aerolinea.tiquetes.Tiquete;
import uniandes.dpoo.aerolinea.modelo.cliente.Cliente;

public class Vuelo {
    
    private String fecha;
    private Ruta ruta;
    private Avion avion;
    private Map<String, Tiquete> tiquetes;

    public Vuelo(String fecha, Ruta ruta, Avion avion) {
        this.fecha = fecha;
        this.ruta = ruta;
        this.avion = avion;
    }

    public String getFecha() {
        return fecha;
    }

    public Ruta getRuta() {
        return ruta;
    }

    public Avion getAvion() {
        return avion;
    }

    public Collection<Tiquete> getTiquetes() {
        return tiquetes.values();
    }

    public int venderTiquetes(Cliente cliente, int cantidad) {
        
        for (int i = 0; i < cantidad; i++) {
            String codigo = this.ruta.getCodigoRuta() + "-" + cliente.getIdentificador() + "-" + tiquetes.size();
            
            Tiquete nuevoTiquete = new Tiquete(codigo, 0, cliente, this); 
            tiquetes.put(codigo, nuevoTiquete);
            cliente.agregarTiquete(nuevoTiquete);
        }
        return 0; 
    }
}