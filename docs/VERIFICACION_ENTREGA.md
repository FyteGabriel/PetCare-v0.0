# Verificación de la entrega PetCare

Fecha: 8 de octubre de 2026.

La entrega incorpora el código final de `Documentos\PetCare` sobre la base `d9b7802` de `main`. Conserva el historial existente, incluida la reversión del PR de Citas y la integración del PR de Categorías. Se incluye el documento técnico por integrante en esta carpeta.

## Comparación con GitHub

- Los archivos Java de Categorías mantienen la lógica publicada; las diferencias en tres archivos son líneas en blanco.
- Las cuatro JSP generales incorporan los bloques completos de los demás módulos y conservan las operaciones de Categorías.
- Se completa el modelo compartido de datos de InicioController para registrar, listar, editar y confirmar desactivaciones.
- La versión final de Citas usa `fecha`, `hora` y los estados `AGENDADA`, `ATENDIDA` y `CANCELADA`, coherentes entre entidades, servicios, controladores y vistas. Se incorpora como código final en un nuevo commit, sin reescribir el merge revertido.
- Los 52 archivos del proyecto copiados se compararon mediante SHA256 con el origen local y coincidieron antes del commit. No se incluyen caché Maven, compilados, carpetas del IDE ni copias auxiliares.

## Validación ejecutada

- Java Temurin 17.0.20.1 y Maven Wrapper: `clean verify`, resultado `BUILD SUCCESS`.
- Prueba `PetCareApplicationTests`: 1 ejecutada, 0 fallos, 0 errores.
- Ejecución del WAR en un puerto de prueba local con una base H2 independiente en memoria.
- Renderizado de las páginas Inicio, Login, Publicidad, Contacto, Registrar, Listar, Actualizar, Desactivar y Dashboard; carga de CSS e imagen de publicidad.
- Registro, consulta, actualización y desactivación de Clientes, Mascotas, Categorías y Servicios, incluyendo sus relaciones y la condición VIP.
- Registro, listado, atención y cancelación de Citas y comprobación de los indicadores del Dashboard.
- Rechazo de correo inválido, fecha anterior, horario ocupado, dueño o categoría inactivos y mascota o servicio inactivos al agendar.

Se registraron 52 comprobaciones satisfactorias en el informe local de validación. Estas pruebas cubren los flujos indicados; no equivalen a una auditoría completa de seguridad, concurrencia o de todas las entradas posibles.

## Características y límites de la versión local

- Requiere Java 17. El Java predeterminado de la máquina era Java 8; para verificar se seleccionó explícitamente el JDK 17 instalado.
- El login es de demostración y no autentica usuarios reales.
- H2 usa memoria y pierde los registros al detener el proceso.
- El CSS referencia `images/login-fondo.jpg`, que no está incluido; se muestra el color de respaldo.
- La condición VIP se almacena y se muestra, pero esta versión no calcula descuentos.
- El Dashboard cuenta todos los registros, sin filtrar por día.
- Los cambios de estado no validan transiciones previas y las desactivaciones no se propagan automáticamente a entidades relacionadas.

Estas características se conservaron para publicar fielmente la versión local final solicitada.
