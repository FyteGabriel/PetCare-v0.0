# PetCare

Sistema de citas veterinarias con Java, Spring Boot, JdbcTemplate, MySQL, JSP, Bootstrap 5 y JavaScript. El informe vigente está en [Google Docs](https://docs.google.com/document/d/1k5WFpM7O5uftDIuuhUokTbaf4si9dCwyNQTJuYLpgjU/edit).

## Arranque automático en Windows con XAMPP

Desde la carpeta del repositorio, ejecuta en PowerShell:

```powershell
powershell.exe -NoProfile -ExecutionPolicy Bypass -File .\scripts\Iniciar-PetCare.ps1
```

El script inicia MySQL de XAMPP si hace falta, abre el panel de XAMPP y ejecuta `scripts/crear-base.sql` para crear `petcare_agenda` y `petcare_agenda_pruebas` cuando no existen. Luego ejecuta `clean install` con las pruebas y, si termina correctamente, `spring-boot:run`. Abre [localhost:8080](http://localhost:8080) e inicia sesión con **admin / admin**. Detén PetCare con **Ctrl+C** y administra MySQL desde el panel de XAMPP.

Si XAMPP está en otra carpeta, agrega `-Xampp "D:\xampp"` al comando. Para cambiar el puerto HTTP de PetCare, agrega `-Puerto 8081`. El script usa MySQL local y toma el puerto, el usuario y la clave de `PETCARE_DB_PORT`, `PETCARE_DB_USER` y `PETCARE_DB_PASSWORD` cuando están definidos.

Si Maven muestra `PKIX path building failed` al descargar dependencias, el script reintenta con el almacén de certificados de Windows. Si el reintento también falla, solicita al soporte de la red que compruebe el certificado institucional antes de volver a ejecutar el script.

## Ejecutar desde IntelliJ IDEA

1. En XAMPP, inicia **MySQL**. Apache solo hace falta si vas a usar phpMyAdmin.
2. Ejecuta `scripts/crear-base.sql` en MySQL. Crea `petcare_agenda` para el programa y `petcare_agenda_pruebas` para Maven. Puedes importar el archivo desde phpMyAdmin.
3. Abre la carpeta con `pom.xml` en IntelliJ. Selecciona un JDK de Java 17 a 26 (por ejemplo, 21, 25 o 26) como **Project SDK** y como JRE de **Maven Runner**. En **Settings > Build Tools > Maven**, selecciona **Use Maven Wrapper** y deja desmarcada la opción **Override** de Local repository. Ejecuta la configuración **PetCare** o el objetivo Maven `spring-boot:run`.
4. Abre [localhost:8080](http://localhost:8080) y entra con **admin / admin**.

Spring Boot 4.0.9 permite usar JDK 25 o 26 para compilar y ejecutar PetCare. El proyecto genera un WAR compatible con Java 17 como mínimo. Usa Maven 3.9.9 a través del Wrapper. No hace falta instalar Maven. En el primer uso, el Wrapper y Maven descargan lo necesario. En terminal, usa `java -version` y `./mvnw -v` (en Windows, `.\mvnw.cmd -v`) para comprobar qué Java usan el sistema y Maven. Configura `JAVA_HOME` con la carpeta del JDK que quieres usar.

El archivo incluido `config/local.properties` usa el usuario local `root` de XAMPP, contraseña vacía y puerto 3306. Si tu instalación usa otros valores, define `PETCARE_DB_USER`, `PETCARE_DB_PASSWORD` y `PETCARE_DB_PORT` en IntelliJ. El proyecto también admite `PETCARE_DB_HOST` y `PETCARE_DB_NAME`.

En PowerShell, puedes ejecutar `.\mvnw.cmd spring-boot:run` y comprobar el proyecto con `.\mvnw.cmd clean verify`. En Linux y macOS usa `./mvnw spring-boot:run`. Las pruebas escriben solo en `petcare_agenda_pruebas`. La aplicación crea las tablas al arrancar y carga cinco ejemplos por entidad cuando todas están vacías. Si quieres iniciar sin ejemplos, define `PETCARE_DATOS_EJEMPLO=false`.

La base anterior `petcare` se conserva. Esta versión usa el esquema simplificado de `petcare_agenda`.

## Probar las cinco reglas

Usa los módulos **Citas** y **Mascotas**. La pantalla sugiere mañana a las 10:30. Si ya ocupaste ese turno, elige otro horario futuro a la hora en punto o a la media hora.

| Regla | Caso aceptado | Caso alternativo o rechazado |
| --- | --- | --- |
| RN1. Descuento VIP | Agenda Consulta general para Luna. Guarda S/ 85.00. | Agenda Consulta general para Max en otro turno. Guarda S/ 100.00, también en fin de semana. |
| RN2. Bloques de 30 minutos | Agenda un turno libre a las 10:30. | Prueba a las 10:15 o en un turno ya ocupado. Si cancelas una cita programada, puedes reutilizar su turno. |
| RN3. Una pendiente por mascota y servicio | Con Vacunación pendiente para Luna, agenda otro servicio en un turno libre. | Intenta otra Vacunación para Luna. Cancela la pendiente y vuelve a intentarlo en un turno libre. |
| RN4. Desactivar mascotas | Desactiva a Nala, que solo tiene una cita atendida. | Intenta desactivar a Luna con Vacunación pendiente. Resuelve sus citas pendientes y repite la baja. |
| RN5. Estado definitivo | Cancela una cita programada o atiéndela indicando un diagnóstico. | Abre el detalle de una cita atendida o cancelada. El estado final se conserva y ya no admite acciones. El servidor también rechaza una segunda solicitud de atención o cancelación. |

Si ya consumiste un caso de demostración, puedes registrar otra mascota o cita desde las mismas pantallas y repetirlo. Las reglas usan el estado y la fecha elegidos en la operación.

## Dashboard

Muestra cinco indicadores puntuales y ocho gráficas individuales de líneas. Los primeros cinco gráficos cubren citas, clientes, mascotas, servicios y categorías. Los otros tres muestran citas atendidas, canceladas y el monto de las atendidas. Cada serie se calcula con datos de MySQL agrupados por fecha de cita. JavaScript dibuja los ejes, los puntos y la línea usando el elemento HTML `canvas`.

## Elegir puerto y JDK

Para iniciar en otro puerto y seleccionar un JDK instalado:

```powershell
.\scripts\Iniciar-PetCare.ps1 -Puerto 8090 -JavaHome 'C:\Java\jdk-21'
```

El parámetro `-JavaHome` es opcional. De forma predeterminada se usa `JAVA_HOME` y Maven Wrapper utiliza el Java disponible en el entorno. El Wrapper descarga Maven 3.9.9 y permite compilar sin instalar Maven por separado. La versión de Spring Boot incluida requiere Java 17 como mínimo. Esta versión del proyecto contempla JDK 17 a 26, incluidos 25 y 26. Si usas Maven instalado, el mínimo es 3.6.3.

En IntelliJ puedes definir `SERVER_PORT=8090` en Environment variables, o añadir `server.port=8090` a `config/local.properties`. También se admite `PETCARE_PORT=8090`. `SERVER_PORT` tiene prioridad sobre `PETCARE_PORT` y el parámetro explícito `-Puerto` tiene prioridad al usar el script.

Para arrancar el WAR ya compilado:

```powershell
java -jar target/petcare-0.0.1-SNAPSHOT.war --server.port=8090
```

El puerto de PetCare es independiente de `PETCARE_DB_PORT`, que corresponde a MySQL.
