package uniandes.dpoo.aerolinea.modelo.tarifas;

import uniandes.dpoo.aerolinea.modelo.Vuelo;
import uniandes.dpoo.aerolinea.modelo.cliente.Cliente;
import uniandes.dpoo.aerolinea.modelo.Ruta;

public abstract class CalculadoraTarifas {
    
    // Constante definida en el UML [cite: 40]
    public static final double IMPUESTO = 0.28;

    // Método principal que orquesta el cálculo [cite: 41]
    public int calcularTarifa(Vuelo vuelo, Cliente cliente) {
        int costoBase = calcularCostoBase(vuelo, cliente);
        int impuestos = calcularValorImpuestos(costoBase);
        return costoBase + impuestos;
    }

    // Métodos que las clases hijas DEBEN implementar [cite: 42, 49, 55]
    protected abstract int calcularCostoBase(Vuelo vuelo, Cliente cliente);
    
    protected abstract double calcularPorcentajeDescuento(Cliente cliente);

    // Métodos de apoyo [cite: 43, 44]
    protected int calcularDistanciaVuelo(Ruta ruta) {
        // Aquí llamamos al método de la clase Ruta (que ya tienes en tu proyecto)
        return ruta.getDistancia(); 
    }

    protected int calcularValorImpuestos(int costoBase) {
        return (int) (costoBase * IMPUESTO);
    }
}