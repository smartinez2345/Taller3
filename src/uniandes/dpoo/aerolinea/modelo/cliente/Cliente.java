package uniandes.dpoo.aerolinea.modelo.cliente;

import java.util.List;
import java.util.ArrayList;
import uniandes.dpoo.aerolinea.tiquetes.Tiquete;
import uniandes.dpoo.aerolinea.modelo.Vuelo;

public abstract class Cliente {
    
    
    protected List<Tiquete> tiquetesSinUsar;
    protected List<Tiquete> tiquetesUsados;

    public Cliente() {
        this.tiquetesSinUsar = new ArrayList<>();
        this.tiquetesUsados = new ArrayList<>();
    }

    public abstract String getTipoCliente();

    public abstract String getIdentificador();

    public void agregarTiquete(Tiquete tiquete) {
        tiquetesSinUsar.add(tiquete);
    }

    public void usarTiquetes(Vuelo vuelo) {
        List<Tiquete> aMover = new ArrayList<>();
        for (Tiquete t : tiquetesSinUsar) {
            if (t.getVuelo().equals(vuelo)) {
                aMover.add(t);
            }
        }
        tiquetesSinUsar.removeAll(aMover);
        tiquetesUsados.addAll(aMover);
    }
}