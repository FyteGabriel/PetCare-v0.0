# PetCare

Java 17, Spring Boot, JdbcTemplate, MySQL de XAMPP y JSP.

1. Iniciar solamente MySQL desde XAMPP. Apache no es necesario.
2. Abrir este directorio como proyecto Maven en IntelliJ y seleccionar el JDK 17.
3. Ejecutar `scripts/crear-base.sql` en MySQL. Copiar `config/local.properties.example` a `config/local.properties` y configurar el usuario y la clave de MySQL de tu equipo.
4. Ejecutar `PetCareApplication` con el directorio de trabajo en la raíz del proyecto. También se puede ejecutar `spring-boot:run` desde Maven en IntelliJ.
5. Abrir http://localhost:8080. La primera pantalla es el login.

Usuarios de demostración: `admin / admin` para gestión completa y `cliente / cliente` para consultar servicios, mascotas y citas del cliente ficticio Ana Pérez (`ana@example.test`). El portal del cliente es de consulta.

Maven utiliza `.m2-repository` dentro del proyecto para evitar rutas sin permiso. Esa caché y la clave local están excluidas de Git y de la entrega.

Para compilar y comprobar: `mvnw.cmd clean verify`. Las pruebas usan exclusivamente `petcare_simple_verificacion`; la aplicación usa `petcare`. Ambas bases deben estar accesibles para el usuario configurado.
