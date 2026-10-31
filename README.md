# PetCare

Aplicación web con Java 17, Spring Boot, JdbcTemplate, JSP, Bootstrap y MySQL de XAMPP. No utiliza JPA ni H2.

## Requisitos

- JDK 17. Configurar `JAVA_HOME` con la carpeta del JDK.
- XAMPP con MySQL iniciado. Apache no es necesario.
- IntelliJ IDEA o una terminal. No hace falta instalar Maven: el proyecto incluye Maven Wrapper.
- Internet durante la primera compilación para descargar Maven y las dependencias. Bootstrap, las imágenes y Chart.js están incluidos en el proyecto.

## Preparar el proyecto

1. Clonar el repositorio o descargar y extraer el ZIP de GitHub:

   ```powershell
   git clone https://github.com/FyteGabriel/PetCare-v0.0.git
   cd PetCare-v0.0
   ```

2. Iniciar MySQL desde el panel de XAMPP.
3. Ejecutar el contenido de `scripts/crear-base.sql` desde una consola MySQL o un cliente SQL. Crea `petcare` y `petcare_simple_verificacion`. Si utilizas phpMyAdmin, iniciar Apache también para acceder a esa herramienta. No es necesario para ejecutar PetCare.
4. Crear la configuración local:

   ```powershell
   Copy-Item config/local.properties.example config/local.properties
   ```

5. Abrir `config/local.properties` y colocar el usuario y la contraseña de MySQL del equipo. El ejemplo usa `root` sin contraseña, habitual en una instalación local de XAMPP. Si tu instalación tiene contraseña, debes escribirla. Este archivo no se sube a GitHub.

La conexión predeterminada es `127.0.0.1:3306`, base `petcare`. El usuario de MySQL necesita permisos para crear tablas y consultar, insertar, actualizar y eliminar registros en ambas bases.

## Ejecutar desde IntelliJ

1. Abrir la carpeta que contiene `pom.xml` como proyecto Maven.
2. Seleccionar JDK 17 como Project SDK y en Maven Runner. Recargar el proyecto Maven.
3. Ejecutar la configuración compartida **PetCare**, incluida en `.run/PetCare.run.xml`. Utiliza `PetCareApplication`, el directorio del proyecto y las dependencias necesarias para JSP.
4. Abrir [http://localhost:8080](http://localhost:8080).

Si no aparece esa configuración, ejecutar el objetivo Maven `spring-boot:run` desde IntelliJ. MySQL debe estar iniciado antes de arrancar Java.

## Ejecutar desde PowerShell

Desde la carpeta del proyecto:

```powershell
.\mvnw.cmd clean verify
.\mvnw.cmd spring-boot:run
```

También puedes ejecutar el archivo generado después de compilar:

```powershell
java -jar target/petcare-0.0.1-SNAPSHOT.war
```

Para detenerlo, presionar **Ctrl+C** en la terminal. En Linux o macOS, usar `sh mvnw clean verify` y `sh mvnw spring-boot:run` con Java 17 y un servidor MySQL accesible.

## Usuarios y datos de prueba

- **admin / admin**: administra categorías, servicios, clientes, mascotas y citas; consulta el dashboard.
- **cliente / cliente**: consulta los servicios, mascotas y citas de Ana Pérez (`ana@example.test`).

Ambos usuarios llegan a **Publicidad** después del login. Son accesos de demostración definidos en `InicioController`, independientes del usuario de MySQL.

Al iniciar con las cinco tablas vacías, se crean automáticamente cinco registros de ejemplo por módulo. Si ya hay datos, se conservan. Para iniciar una base vacía sin ejemplos, definir `PETCARE_DATOS_EJEMPLO=false`.

## Configuración en otro equipo

Se pueden definir estas variables de entorno en la terminal o en la configuración de ejecución de IntelliJ:

| Variable | Valor predeterminado | Uso |
| --- | --- | --- |
| `PETCARE_DB_HOST` | `127.0.0.1` | Servidor MySQL |
| `PETCARE_DB_PORT` | `3306` | Puerto MySQL |
| `PETCARE_DB_NAME` | `petcare` | Base de la aplicación |
| `PETCARE_DB_USER` | Según la configuración local | Usuario MySQL |
| `PETCARE_DB_PASSWORD` | Según la configuración local | Contraseña MySQL |
| `PETCARE_DATOS_EJEMPLO` | `true` | Cargar ejemplos en tablas vacías |
| `SERVER_PORT` | `8080` | Puerto de la aplicación |

La base debe existir antes de iniciar. El programa crea las tablas mediante `schema.sql`, pero no migra automáticamente bases de versiones anteriores. Para probar con otra base, crear una base nueva en MySQL y definir `PETCARE_DB_NAME` con su nombre; conservar la anterior como respaldo.

## Verificación y problemas habituales

`clean verify` compila, ejecuta las pruebas y genera el WAR. Las pruebas usan exclusivamente `petcare_simple_verificacion` en el mismo servidor y puerto configurados; eliminan y recrean registros de prueba. No guardar información personal en esa base.

- **No conecta a MySQL**: comprobar que MySQL está iniciado y revisar servidor, puerto, usuario, clave y existencia de las bases.
- **Access denied**: revisar las credenciales y permisos del usuario MySQL.
- **Puerto 8080 ocupado**: detener otra ejecución o definir `SERVER_PORT=8081` y abrir ese puerto.
- **Maven intenta usar F:\PetCare**: quitar esa ruta de Settings > Build Tools > Maven > Local repository y permitir la configuración del proyecto. `.mvn/maven.config` usa `.m2-repository` dentro de esta carpeta.
- **No encuentra JSP al ejecutar desde IntelliJ**: usar la configuración compartida **PetCare** o Maven `spring-boot:run`, con la raíz del proyecto como directorio de trabajo.

La caché `.m2-repository`, los archivos de IntelliJ, `target` y las credenciales locales están excluidos de Git. Cada equipo debe generar su propia configuración local.
