# Demostración manual de reglas de negocio

Las reglas se ejecutan al guardar operaciones habituales de PetCare. El expositor modifica datos desde las pantallas y comprueba los resultados en la agenda.

## Preparación desde las interfaces

1. En **Categorías**, registrar **General**, **Urgencias** y **Control**.
2. En **Servicios**, registrar un servicio General de **S/ 100**, uno de Urgencias de **S/ 100** y uno de Control de **S/ 40**, asociados a sus respectivas categorías.
3. Crear propietarios distintos para cada caso desde **Clientes** y registrar sus mascotas desde **Mascotas**. Un propietario regular tiene **Cliente VIP** desmarcado.
4. En **Citas**, elegir turnos futuros libres a la hora en punto o a la media hora. Usar horas distintas en todas las reservas.
5. Para completar una cita: **Atender**, ingresar un diagnóstico y pulsar **Guardar atención**. Su estado cambia de PROGRAMADA a ATENDIDA.
6. Atender o cancelar la cita anterior antes de reservar el mismo servicio para la misma mascota. El sistema rechaza dos citas pendientes de esa combinación.

Las demostraciones funcionan cualquier día. El día de la exposición se eligen los turnos futuros. Una cita programada puede registrarse como atendida durante la demostración.

## RN1. Descuento VIP del 15 %

**Condición y decisión:** si el propietario es VIP, se aplica el 15 % después del posible recargo de Urgencias. Tiene prioridad sobre bienvenida y familia. Un Control gratuito conserva su monto cero.

1. Crear un propietario con una mascota y marcar **Cliente VIP**.
2. Agendar General de S/ 100. En **Monto S/** se observa **85.00**.
3. Atender la cita.
4. Editar al propietario, desmarcar **Cliente VIP** y guardar.
5. Agendar nuevamente General en otro turno. Con una mascota y una atención previa se observa **100.00**.
6. Mostrar en la agenda ambos importes. El cambio de condición afecta las nuevas reservas; la primera conserva 85.00.

## RN2. Recargo de Urgencias del 20 %

**Condición y decisión:** si la categoría del servicio es Urgencias, se incrementa el precio base en 20 % y después se aplica un solo descuento cuando corresponda.

1. Usar un regular con una mascota y al menos una cita ATENDIDA. Así no se activa bienvenida ni familia.
2. Agendar General de S/ 100 y mostrar **100.00**. Atenderla.
3. Agendar Urgencias de S/ 100 y mostrar **120.00**. Atenderla.
4. Marcar **Cliente VIP**, guardar y agendar otra Urgencia: **102.00**, resultado de 100 × 1.20 × 0.85.
5. Comparar los tres registros en la agenda.

## RN3. Bienvenida del 10 %

**Condición y decisión:** un regular sin citas PROGRAMADAS ni ATENDIDAS entre todas sus mascotas recibe 10 % de bienvenida. La primera reserva ocupa esa oportunidad; cancelarla la recupera si no hay otras citas vigentes ni atendidas.

1. Crear otro propietario regular con una mascota, sin citas.
2. Agendar General de S/ 100: **90.00**.
3. Pulsar **Cancelar** y confirmar. Comprobar el estado **CANCELADA**.
4. Agendar General otra vez: **90.00**, porque recuperó la oportunidad.
5. Atender esta segunda cita y agendar General nuevamente: **100.00**.
6. Comparar las filas: cancelar recuperó bienvenida; atenderla consumió el beneficio.

## RN4. Beneficio familiar del 5 %

**Condición y decisión:** un regular con dos o más mascotas activas y sin bienvenida recibe 5 %. VIP conserva 15 % y los descuentos no se suman.

1. Usar otro regular con una cita ATENDIDA.
2. Registrar dos mascotas activas bajo ese propietario.
3. Agendar General de S/ 100 para una mascota: **95.00**.
4. Desde Mascotas, desactivar la otra mascota, que no debe tener citas pendientes.
5. Atender la reserva de 95.00.
6. Agendar General para la mascota que sigue activa: **100.00**.
7. Mostrar el estado **Inactiva** de la segunda mascota y los dos montos en la agenda.

## RN5. Control gratuito por fidelidad

**Condición y decisión:** cada cinco citas ATENDIDAS con monto positivo generan un Control gratuito para cualquiera de las mascotas del propietario. Un Control gratuito PROGRAMADO o ATENDIDO consume una oportunidad; cancelarlo la devuelve. Las atenciones gratuitas no generan nuevas oportunidades.

1. Crear otro regular con una mascota.
2. Completar cuatro citas de General con monto positivo. Cada una debe quedar **ATENDIDA**.
3. Agendar Control: **40.00**. Todavía no se han completado cinco atenciones.
4. Atender ese Control. Ahora hay cinco atenciones con costo.
5. Agendar Control nuevamente: **0.00**.
6. Cancelar este Control gratuito y volver a agendarlo: **0.00**. La cancelación recuperó la oportunidad.
7. Atenderlo y agendar otro Control: **40.00**. La oportunidad ya se consumió y el Control gratuito no generó otro crédito.
8. Mostrar los estados y los importes de estas reservas en la agenda.

## Evidencia de la exposición

En cada caso, mostrar primero el dato que activa la regla, realizar la operación y señalar **Monto S/** y **Estado** en la agenda. Registrar una captura del caso que cumple la condición y otra del caso de comparación.

Las reservas anteriores conservan el monto acordado. Para repetir un escenario desde cero, crear un propietario nuevo desde Clientes.

Los porcentajes, las categorías operativas y el umbral de cinco atenciones son las políticas adoptadas para este prototipo; se aplican en CitaServiceImpl. Los importes describen el costo registrado de la atención, sin afirmar que el sistema registre cobros.
