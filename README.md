# PetCare

Aplicación académica sencilla para gestionar una veterinaria con Java 17, Spring Boot, Spring MVC, Spring Data JPA, H2 y JSP.

## Funciones

- Clientes: registrar, listar, editar, marcar como VIP y desactivar.
- Mascotas: CRUD básico y relación con su dueño.
- Categorías: CRUD básico.
- Servicios: CRUD básico, precio y relación con categoría.
- Citas: agendar, listar, atender y cancelar.
- Dashboard: indicadores y control rápido de citas.
- Páginas comunes: inicio, login de demostración, publicidad y contacto.

## Interfaces compartidas

- `create.jsp`: todos los registros.
- `read.jsp`: todos los listados.
- `update.jsp`: todas las actualizaciones y atención de citas.
- `delete.jsp`: todas las desactivaciones y cancelaciones.

La lógica Java permanece separada por módulo en `controller`, `service`, `repository` y `model`.

## Ejecutar

1. Configurar JDK 17.
2. Ejecutar `PetCareApplication.java` desde IntelliJ, o usar `mvnw.cmd spring-boot:run`.
3. Abrir `http://localhost:8080`.

La base de datos H2 funciona en memoria, por lo que los datos se reinician al detener la aplicación.
