# Verificación de ejecución

Fecha: 31 de octubre de 2026.

Se preparó una copia limpia con los archivos del repositorio, sin target, configuración de IntelliJ ni credenciales privadas. Se creó config/local.properties a partir del ejemplo de XAMPP.

- Maven Wrapper: clean verify completó correctamente con Java 17. Se reutilizó la caché de dependencias de Maven para esta comprobación.
- Pruebas Java/JDBC: 31 aprobadas, sin errores ni pruebas omitidas, contra petcare_simple_verificacion.
- Ejecución: el WAR generado arrancó con java -jar sobre una base MySQL nueva, separada de la base de trabajo.
- Primer arranque: se crearon las cinco tablas y cinco registros de ejemplo por módulo, con sus relaciones.
- Pantallas: 30 comprobaciones HTTP aprobadas para JSP, edición, confirmaciones, periodos de datos y permisos.
- Acceso: admin y cliente llegan a Publicidad; el cliente conserva acceso de consulta y no puede administrar los módulos.
- Recursos: los archivos de Bootstrap, Chart.js e imágenes se incluyen en el proyecto.

Contacto no contiene formulario; Publicidad conserva la imagen y el enlace de contacto. El dashboard muestra cinco gráficos de puntos unidos por líneas, sin contadores ni selector de periodo. Se retiró paginaActiva de los controladores y del menú.

Las instrucciones reproducibles de preparación y ejecución están en README.md. Cada equipo debe instalar Java 17, iniciar MySQL, crear las bases y configurar sus propias credenciales. No se comprobó la interfaz de IntelliJ en otros sistemas operativos; el WAR sí se ejecutó desde la copia limpia.
