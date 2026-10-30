# Arquitectura actual

Una ruta de módulo (/clientes, /mascotas, /categorias, /servicios o /citas) llega a su controlador.
La pantalla obtiene registros y opciones mediante las interfaces de servicio y devuelve su JSP propia.
Cada POST pasa al servicio para validar y normalizar; el repositorio ejecuta SQL parametrizado con JdbcTemplate.
El esquema, claves foráneas y reservas de horario se definen en schema.sql.

CitaService calcula el descuento y guarda su monto final como valor histórico, además de la fecha de registro.
Atender exige diagnóstico, cambia PROGRAMADA a ATENDIDA y libera el horario dentro de una transacción.
Cancelar cambia a CANCELADA y conserva el historial. Los precios y montos utilizan BigDecimal.

DashboardController reutiliza Clientes y Citas sin DashboardService ni DashboardRepository.
Presenta cinco indicadores y cinco series; no hay actualización automática en segundo plano.

La presentación utiliza Bootstrap local y styles.css con pocos ajustes.
app.js filtra tablas y avisa si faltan opciones activas. El contenido funciona sin JavaScript;
el menú móvil usa el bundle oficial de Bootstrap.

Para requisitos de pantallas y límites consulta INTERFACES_DOCUMENTO.md y README.md.
