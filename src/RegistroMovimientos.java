import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public class RegistroMovimientos {
    //Instancia estática volátil para asegurar visibilidad segura ante hilos
    private static volatile RegistroMovimientos instanciaUnica;
    //Lista interna que almacena el historial de movimientos
    private List<MovimientoInsumo> historial;
    //Constructor privado para evitar que se use 'new RegistroMovimiento()' desde afuera
    private RegistroMovimientos() {
        this.historial = new ArrayList<>();
        System.out.println("[Sistema] Registro Compartido de Movimientos inicializado.");
    }
    //Metodo estático de acceso público
    public static RegistroMovimientos getInstance(){
        //Si la instancia es única nadie la creó todavía
        if(instanciaUnica == null){
            synchronized (RegistroMovimientos.class){
                if (instanciaUnica == null){
                    //Se crea por primera vez
                    instanciaUnica = new RegistroMovimientos();
                }
            }
        }
        //Devolvemos la instancia que se creó recientemente o que ya estaba creada antes
        return instanciaUnica;
    }
   //Metodo para calcular el saldo actual de un insumo sumando entradas y restando salidas
    public synchronized int calcularSaldo(String codigoInsumo) {
        int saldo = 0;
        for(MovimientoInsumo m : historial){
            if(m.getCodigoInsumo().equalsIgnoreCase(codigoInsumo)){
                if(m.getTipo().equalsIgnoreCase("ENTRADA")) {
                    saldo += m.getCantidad();
                }else if(m.getTipo().equalsIgnoreCase("SALIDA")){
                    saldo -= m.getCantidad();
                }
            }
        }
        return Math.max(0, saldo); //El saldo nunca puede ser negativo
    }
    //Metodo para registrar un movimiento
    public synchronized boolean registrarMovimiento(String codigo, String tipo, int cantidad, String sector, String fecha){
        //Restricción: Las cantidades deben ser positivas
        if(cantidad <= 0){
            System.out.println("Error [" +sector+ "]: La cantidad debe ser mayor a cero.");
            return false;
        }
        //Validar tipo de movimiento
        String tipoUpper = tipo.toUpperCase();
        if(!tipoUpper.equals("ENTRADA") && !tipoUpper.equals("SALIDA")){
            System.out.println("Error: Tipo de movimiento inválido (debe ser ENTRADA o SALIDA).");
            return false;
        }
        //Restricción: Las salidas no pueden superar el saldo disponible
        if(tipoUpper.equals("SALIDA")){
            int saldoActual = calcularSaldo(codigo);
            if(cantidad > saldoActual){
                System.out.println("Rechazado [" +sector+ "]: Stock insuficiente para retirar " +cantidad+ " de [" +codigo+ "]. Saldo actual: " +saldoActual);
                return false;
            }
        }
        //Si pasa las validaciones, creamos el movimiento inmutable y lo sumamos al registro
        MovimientoInsumo nuevoMovimiento = new MovimientoInsumo(codigo, tipoUpper, cantidad, sector, fecha);
        historial.add(nuevoMovimiento);
        System.out.println("[" +sector+ "] Registrada " +tipoUpper+ " de " +cantidad+ " u. de [" +codigo+ "]");
        return true;
    }
    //Metodo para consultar historial completo protegido
    public synchronized List<MovimientoInsumo> getHistorialCompleto(){
        return Collections.unmodifiableList(historial); //Impide que el cliente modifique la lista original
    }

    //Metodo para consultar y filtrar el historial por insumo y sector
    public synchronized void mostrarHistorialFiltrado(String codigoFiltro, String sectorFiltro){
        System.out.println("\nFILTRO DE MOVIMIENTOS (Insumo: " +(codigoFiltro != null ? codigoFiltro : "Todos")+ " | Sector: " +(sectorFiltro != null ? sectorFiltro : "Todos")+ ").");
        boolean encontrado = false;

        for(MovimientoInsumo m : historial){
            boolean coincideInsumo = (codigoFiltro == null || m.getCodigoInsumo().equalsIgnoreCase(codigoFiltro));
            boolean coincideSector = (sectorFiltro == null || m.getSector().equalsIgnoreCase(sectorFiltro));

            if(coincideInsumo && coincideSector){
                System.out.println("-[" +m.getFecha()+ "] Sector: " +m.getSector()+ " ➔ " +m.getTipo()+ " de " +m.getCantidad()+ " u. [Insumo: " +m.getCodigoInsumo()+ "]");
                encontrado = true;
            }
        }
        if(!encontrado){
            System.out.println("No se registran movimientos con los filtros indicados.");
        }
    }
}