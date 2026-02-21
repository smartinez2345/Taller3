package uniandes.dpoo.aerolinea.modelo.cliente;

public class ClienteNatural extends Cliente {
    
    public static final String NATURAL = "Natural";
    private String nombre;

    public ClienteNatural(String nombre) {
        super(); // Llama al constructor de Cliente para inicializar las listas
        this.nombre = nombre;
    }

    @Override
    public String getIdentificador() {
        return nombre; // En este caso, el nombre es su ID
    }

    @Override
    public String getTipoCliente() {
        return NATURAL;
    }
}