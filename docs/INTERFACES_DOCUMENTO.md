# Correspondencia con el documento del Grupo 4

Referencia: Copia de Construcción de Software Grupo N°4 (1).pdf, páginas 8 a 12.
El documento enumera nueve interfaces I1–I9. Inicio agrega la décima pantalla navegable.

- I1: login.jsp y /login, acceso académico de demostración mediante InicioController.
- I2: publicidad.jsp y /publicidad, consulta general, vacunación y desparasitación.
- I3: contacto.jsp y /contacto, información de contacto, sin formulario.
- I4: dashboard.jsp y /dashboard, cinco gráficos de puntos unidos por líneas y una tabla de datos desplegable; muestra siete días por defecto.
- I5: categorias.jsp y /categorias, nombre, descripción, estado y F01–F04.
- I6: servicios.jsp y /servicios, categoría, nombre, descripción, precio, estado y F05–F08.
- I7: clientes.jsp y /clientes, nombres, apellidos, teléfono, correo, VIP, estado y F09–F12.
- I8: mascotas.jsp y /mascotas, cliente, nombre, especie, raza, nacimiento, estado y F13–F16.
- I9: citas.jsp y /citas, mascota, servicio, fecha/hora, motivo, descuento, monto, diagnóstico, estado y F17–F20.
- Inicio adicional: inicio.jsp y /inicio, entrada a las páginas públicas y de gestión.

Cada módulo CRUD tiene una única JSP propia que reúne formulario y tabla, como exige la página 10.
Editar selecciona el registro dentro de esa pantalla; desactivar abre allí la confirmación.
La atención y cancelación de citas permanecen en la pantalla Citas.

Bootstrap 5.3.8 está empaquetado en src/main/webapp/vendor/bootstrap con su licencia MIT.
Se utilizan container, row, col-*, form-label, form-control, form-select, btn y table-responsive.
El menú móvil utiliza navbar-collapse y el bundle JavaScript de Bootstrap.

RN1: VIP 15%, sin acumulación. RN2: regular en fin de semana 10%.
RN3: una cita PROGRAMADA por horario. RN4: fecha/hora estrictamente futura en America/Lima.
RN5: diagnóstico obligatorio para atender. RN6: baja lógica que conserva relaciones.

Decisiones que se apartan de la tecnología o acceso descritos en el PDF:
- JDBC sustituye JPA por petición expresa del usuario; H2 se conserva.
- Login mantiene el acceso demostrativo previo, sin autenticación real de personal.
- Las series por atención/cancelación se agrupan por fecha programada; las altas, por fecha de registro.
