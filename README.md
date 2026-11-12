# Ejercicio 2.2.8 - Registro Compartido de Movimientos de Insumos
## Contexto del Problema
- Los sectores de depósito, consultorios y laboratorio registran por separado los movimientos de insumos. La administración necesita consultar un historial unificado para identificar entradas, salidas y sectores responsables.
## Objetivo
- Centralizar información mediante Singleton y proteger la integridad de un registro compartido.
### Requisitos funcionales:
* Registrar movimientos con código de insumo, tipo de movimiento, cantidad, sector y fecha.
* Admitir movimientos de entrada y salida.
* Consultar el historial completo o filtrarlo por insumo y sector.
* Calcular el saldo de cada insumo a partir de sus movimientos.
### Restricciones técnicas:
* Debe existir una única instancia del registro durante la ejecución.
* Los tres sectores deben utilizar el mismo objeto.
* Las cantidades deben ser positivas y las salidas no pueden superar el saldo disponible.
* Los movimientos registrados no deben poder editarse ni eliminarse desde el código cliente.
* El saldo inicial de cada insumo debe incorporarse mediante un movimiento de entrada.
# Salida por Consola
<img width="1029" height="525" alt="image" src="https://github.com/user-attachments/assets/2f32bf29-835d-4f94-a788-067843088f25" />
<img width="1040" height="208" alt="image" src="https://github.com/user-attachments/assets/952cd9bc-9a2b-417f-bc94-a5acd3475ba6" />
