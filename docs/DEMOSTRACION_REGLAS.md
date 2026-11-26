# Demostración manual de las reglas de PetCare

Registra un propietario VIP, otro regular y una mascota para cada uno. En Categorías crea General y Urgencias. En Servicios registra Consulta general y Atención urgente a S/ 100, cada una en su categoría. Elige turnos futuros libres a la hora o a la media hora.

| Regla | Qué hacer en la interfaz | Qué se observa |
| --- | --- | --- |
| RN1. Descuento VIP del 15 % | Agenda Consulta general para la mascota del cliente VIP y luego para la del cliente regular, en turnos distintos. | La agenda muestra S/ 85 y S/ 100 respectivamente. |
| RN2. Recargo de Urgencias del 20 % | Agenda Atención urgente para cada mascota. | El cliente regular obtiene S/ 120. Para el VIP, el descuento del 15 % se calcula sobre S/ 120 y el monto final es S/ 102. |
| RN3. Una cita pendiente por mascota y servicio | Con Consulta general PROGRAMADA, intenta reservar el mismo servicio para la misma mascota en otro turno libre. Cancela la primera cita y vuelve a intentarlo. | El primer intento muestra un mensaje y no crea otra fila. Tras la cancelación se registra una nueva cita PROGRAMADA. |
| RN4. Baja de mascota con agenda resuelta | En Mascotas, pulsa Desactivar para una mascota con una cita PROGRAMADA. En Citas, atiende o cancela todas sus pendientes y repite la baja. | Primero aparece el mensaje sobre las citas pendientes. Después la mascota figura Inactiva, deja de aparecer en Nueva cita y conserva su historial. |
| RN5. Cierre definitivo de la cita | En Citas, pulsa Atender, registra un diagnóstico y guarda. Cancela otra cita PROGRAMADA. Abre ambas desde Ver. | La primera queda ATENDIDA y conserva el diagnóstico. La segunda queda CANCELADA. Ambas ofrecen consulta y ya no permiten atender o cancelar. |

Para repetir RN4, utiliza otra mascota activa. Las citas guardadas conservan el importe acordado al reservar.
