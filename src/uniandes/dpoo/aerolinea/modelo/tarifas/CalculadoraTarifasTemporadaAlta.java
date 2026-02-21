package uniandes.dpoo.aerolinea.modelo.tarifas;

import uniandes.dpoo.aerolinea.modelo.Vuelo;
import uniandes.dpoo.aerolinea.modelo.cliente.Cliente;

public class CalculadoraTarifasTemporadaAlta extends CalculadoraTarifas {

    protected final int COSTO_POR_KM = 1000; // Más caro por ser temporada alta

    @Override
    protected int calcularCostoBase(Vuelo vuelo, Cliente cliente) {
        int distancia = calcularDistanciaVuelo(vuelo.getRuta());
        // En temporada alta, a veces se cobra parejo o el descuento es mínimo
        return distancia * COSTO_POR_KM;
    }

    @Override
    protected double calcularPorcentajeDescuento(Cliente cliente) {
        // Usualmente en temporada alta no hay descuentos, pero si el UML pide, 
        // aquí podrías retornar un valor pequeño. Por ahora, 0.
        return 0.0;
    }
}