	package uniandes.dpoo.aerolinea.modelo.cliente;

import org.json.JSONObject;

/**
 * Esta clase se usa para representar a los clientes de la aerolínea que son empresas
 */
public class ClienteCorporativo extends Cliente {
    
    // Constantes y Atributos según el UML [cite: 33]
    public static final String CORPORATIVO = "Corporativo";
    public static final int GRANDE = 1;
    public static final int MEDIANA = 2;
    public static final int PEQUENA = 3;

    private String nombreEmpresa;
    private int tamanoEmpresa;

    // Constructor
    public ClienteCorporativo(String nombreEmpresa, int tamano) {
        super(); // Inicializa las listas de tiquetes en la clase Padre [cite: 33]
        this.nombreEmpresa = nombreEmpresa;
        this.tamanoEmpresa = tamano;
    }

    // Implementación de métodos abstractos de la clase Padre 
    @Override
    public String getIdentificador() {
        return nombreEmpresa;
    }

    @Override
    public String getTipoCliente() {
        return CORPORATIVO;
    }

    public int getTamanoEmpresa() {
        return tamanoEmpresa;
    }

    /**
     * Crea un nuevo objeto de tipo a partir de un objeto JSON.
     */
    public static ClienteCorporativo cargarDesdeJSON(JSONObject cliente) {
        String nombreEmpresa = cliente.getString("nombreEmpresa");
        int tam = cliente.getInt("tamanoEmpresa");
        return new ClienteCorporativo(nombreEmpresa, tam);
    }

    /**
     * Salva este objeto de tipo ClienteCorporativo dentro de un objeto JSONObject
     */
    public JSONObject salvarEnJSON() {
        JSONObject jobject = new JSONObject();
        jobject.put("nombreEmpresa", this.nombreEmpresa);
        jobject.put("tamanoEmpresa", this.tamanoEmpresa);
        jobject.put("tipo", CORPORATIVO);
        return jobject;
    }
}