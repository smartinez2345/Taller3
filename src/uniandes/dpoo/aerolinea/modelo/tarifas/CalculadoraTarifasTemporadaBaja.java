package uniandes.dpoo.aerolinea.modelo.tarifas;

import uniandes.dpoo.aerolinea.modelo.Vuelo;
import uniandes.dpoo.aerolinea.modelo.cliente.Cliente;
import uniandes.dpoo.aerolinea.modelo.cliente.ClienteCorporativo;

public class CalculadoraTarifasTemporadaBaja extends CalculadoraTarifas {

    protected final int COSTO_POR_KM_NATURAL = 600;
    protected final int COSTO_POR_KM_CORPORATIVO = 900;
    protected final double DESCUENTO_GRANDES = 0.2;
    protected final double DESCUENTO_MEDIANAS = 0.1;
    protected final double DESCUENTO_PEQUENAS = 0.02;

    @Override
    protected int calcularCostoBase(Vuelo vuelo, Cliente cliente) {
        int distancia = calcularDistanciaVuelo(vuelo.getRuta());
        int costoPorKm = (cliente.getTipoCliente().equals("Natural")) ? COSTO_POR_KM_NATURAL : COSTO_POR_KM_CORPORATIVO;
        
        int costoBase = distancia * costoPorKm;
        double descuento = calcularPorcentajeDescuento(cliente);
        
        return (int) (costoBase * (1 - descuento));
    }

    @Override
    protected double calcularPorcentajeDescuento(Cliente cliente) {
        if (cliente instanceof ClienteCorporativo) {
            ClienteCorporativo corp = (ClienteCorporativo) cliente;
            int tamano = corp.getTamanoEmpresa();
            if (tamano == ClienteCorporativo.GRANDE) return DESCUENTO_GRANDES;
            if (tamano == ClienteCorporativo.MEDIANA) return DESCUENTO_MEDIANAS;
            if (tamano == ClienteCorporativo.PEQUENA) return DESCUENTO_PEQUENAS;
        }
        return 0.0; // Clientes naturales no tienen descuento en temporada baja según el ejemplo
    }
}