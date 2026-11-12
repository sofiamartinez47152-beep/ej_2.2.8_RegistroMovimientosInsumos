public class Main {
    public static void main(String[] args) {
        System.out.println("PRUEBA DEL REGISTRO COMPARTIDO DE MOVIMIENTOS (HOSPITAL)\n");
        //Obtenemos la instancia del Singleton desde los tres sectores diferentes
        RegistroMovimientos deposito = RegistroMovimientos.getInstance();
        RegistroMovimientos consultorios = RegistroMovimientos.getInstance();
        RegistroMovimientos laboratorio = RegistroMovimientos.getInstance();
        //Verificamos que todos comparten exactamente la misma instancia
        System.out.println("¿Depósito, Consultorios y Laboratorio comparten el mismo registro?: " +(deposito == consultorios && consultorios == laboratorio)+ "\n");
        //Incorporamos el saldo inicial mediante un movimiento de entrada
        System.out.println("REGISTRANDO STOCK INICIAL (ENTRADAS)...");
        deposito.registrarMovimiento("BARBIJOS-01", "ENTRADA", 500, "Depósito Central", "2026-11-12");
        deposito.registrarMovimiento("ALCOHOL-02", "ENTRADA", 100, "Depósito Central", "2026-11-12");
        //Registramos movimientos de salida desde distintos sectores
        System.out.println("\nREGISTRANDO SALIDAS DESDE SECTORES...");
        consultorios.registrarMovimiento("BARBIJOS-01", "SALIDA", 120, "Consultorios", "2026-11-12");
        laboratorio.registrarMovimiento("ALCOHOL-02", "SALIDA", 30, "Laboratorio", "2026-11-12");
        //Probamos las restricciones técnicas de validación (Salidas excesivas o cantidades negativas)
        System.out.println("\nPROBANDO RESTRICCIONES TÉCNICAS Y DE SEGURIDAD...");
        consultorios.registrarMovimiento("BARBIJOS-01", "SALIDA", 9999, "Consultorios", "2026-11-12"); //Debe rechazar por superar el saldo
        laboratorio.registrarMovimiento("ALCOHOL-02", "ENTRADA", -15, "Laboratorio", "2026-11-12"); //Debe rechazar por cantidad negativa
        //Consultamos los saldos actuales calculados a partir de los movimientos
        System.out.println("\n[Cálculo de Saldos Actuales en el Sistema]:");
        System.out.println("- Stock actual de Barbijos (BARBIJOS-01): " +deposito.calcularSaldo("BARBIJOS-01")+ " unidades");
        System.out.println("- Stock actual de Alcohol (ALCOHOL-02): " +deposito.calcularSaldo("ALCOHOL-02")+ " unidades");
        //Consultamos el historial aplicando filtros por insumo y por sector
        deposito.mostrarHistorialFiltrado("BARBIJOS-01", null);
        laboratorio.mostrarHistorialFiltrado(null, "Laboratorio");
    }
}