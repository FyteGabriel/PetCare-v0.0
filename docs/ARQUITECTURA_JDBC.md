# Arquitectura actual

Cada módulo tiene su controlador, interfaz de servicio, implementación, interfaz DAO, repositorio JdbcTemplate y JSP. Los modelos son clases Java sin JPA.

Cliente guarda nombre completo, teléfono, correo, VIP y estado activo. Mascota guarda nombre, especie, dueño y estado activo. Categoría solo guarda nombre y estado. Servicio guarda nombre, precio, categoría y estado. Todos tienen un identificador.

Cita guarda fecha y hora, motivo, estado, diagnóstico, monto final, mascota y servicio. El descuento se calcula al agendar; no se almacena su porcentaje. Se conserva el monto para que el historial no cambie al editar un precio.

MySQL genera horario_reservado según la fecha y el estado de la cita. Su índice único evita reservas simultáneas. Esta columna técnica no necesita un atributo Java ni un campo en la JSP.

Los cinco gráficos agrupan las citas por su fecha programada y estado actual: total, atendidas, canceladas, pendientes y monto atendido. No representan la fecha en que se registró cada cambio.

La ejecución se realiza desde IntelliJ con Java 17. XAMPP solo proporciona MySQL. Login permite admin/admin y cliente/cliente. El cliente consulta únicamente los datos del propietario ficticio asociado a su cuenta.
