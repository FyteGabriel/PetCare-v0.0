# Verificación de PetCare

Fecha: 29 de octubre de 2026.

- `mvnw.cmd verify`: 31 pruebas, sin fallos ni errores, contra MySQL de XAMPP.
- Ejecución comprobada con `spring-boot:run`, usando Java 17 y la configuración Maven del proyecto.
- 43 comprobaciones HTTP: login inicial, sesiones, permisos de administrador y cliente, formularios, JSP, imágenes y cinco gráficas con periodos de 7, 14 y 30 días.
- Las imágenes PNG y SVG responden con su tipo de contenido correcto y aparecen en Publicidad y Contacto.
- El cliente no accede a los módulos ni a las operaciones de administración, y solo consulta sus mascotas y citas de ejemplo.
- La aplicación usa `petcare`; las pruebas usan exclusivamente `petcare_verificacion`.

Límites del prototipo: dos usuarios de demostración, portal de cliente de consulta y formulario de contacto sin envío. No utiliza JPA ni H2.
