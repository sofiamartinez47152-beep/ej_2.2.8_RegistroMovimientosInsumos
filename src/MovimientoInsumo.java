public class MovimientoInsumo {
    //Atributos finales para garantizar que una vez creado el movimiento, nadie pueda alterar sus datos
    private final String codigoInsumo;
    private final String tipo; //puede ser "ENTRADA" o "SALIDA"
    private final int cantidad;
    private final String sector;
    private final String fecha;
    //Constructor para inicializar el movimiento
    public MovimientoInsumo(String codigoInsumo, String tipo, int cantidad, String sector, String fecha){
        this.codigoInsumo = codigoInsumo;
        this.tipo = tipo;
        this.cantidad = cantidad;
        this.sector = sector;
        this.fecha = fecha;
    }
    //Metodos getters (Solo lectura: no existen setters para proteger la integridad)
    public String getCodigoInsumo() {
        return codigoInsumo;
    }
    public String getTipo() {
        return tipo;
    }
    public int getCantidad() {
        return cantidad;
    }
    public String getSector() {
        return sector;
    }
    public String getFecha() {
        return fecha;
    }
}