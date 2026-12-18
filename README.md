Sistema de Reserva de Clases de Gimnasio
Proyecto final del curso Programación de Lenguajes de Cuarta Generación - Universidad Central.
Repositorio: https://github.com/Aavl78/gimnasio

Integrantes
Andrés Vargas León
Jose Gabriel Castro Berrocal
Roberth Cordero Alvarez

Tecnologías usadas
Java 21 o superior, Spring Boot, Spring Security, Spring Data JPA, base de datos H2,
Thymeleaf, Bootstrap, Maven, Apache POI (Excel) y OpenPDF (PDF).

Cómo ejecutar el proyecto
1. Tener instalado Java 21 o superior.
2. Abrir la carpeta del proyecto en Visual Studio Code.
3. En la terminal escribir: mvnw.cmd spring-boot:run
4. Cuando aparezca "Started GimnasioApplication", abrir http://localhost:8080

Usuarios de prueba
Administrador (entrenador): admin@gimnasio.com / admin123
Entrenador 2: entrenador2@gimnasio.com / entrenador123
Cliente al día: cliente@gimnasio.com / cliente123
Cliente al día 2: cliente2@gimnasio.com / cliente123
Cliente moroso: moroso@gimnasio.com / cliente123

Datos de prueba (se crean solos la primera vez que arranca)
Yoga (finalizada): clase de ayer, con una reserva de Cliente Prueba
Pilates (llena): cupo 1, reservada por Ana Rojas
Spinning: mañana 18:00, reservada por Cliente Prueba
Funcional: mañana 18:30, se cruza con Spinning
Zumba: en 2 días, libre
Las fechas se calculan desde el día del primer arranque.
Para volver a crearlas: apagar la aplicación y borrar la carpeta data.

Qué hace el sistema
Acceso: registro de clientes, inicio de sesión, recuperación de contraseña y cierre de sesión.
Cliente: actualizar su perfil, ver clases, matricularse, cancelar reservas,
ver sus reservas activas e históricas y su estado e historial de pagos.
Administrador: gestión de clientes y clases, registro de pagos, consulta de morosos,
monitoreo de reservas con filtros y reportes.

Reportes (solo administrador)
Reporte de clases: clases entre dos fechas con cupo, matriculados, cancelaciones
y lista de clientes. Se exporta a Excel y a PDF.
Reporte de morosos: clientes morosos con su contacto, fecha del último vencimiento
y días de atraso. Se exporta a PDF.

Reglas de reserva (en ReservaService)
R1 cliente al día, R2 cupo disponible, R3 clase vigente, R4 sin choque de horario,
R5 sin reservas duplicadas, R6 estados ACTIVA y CANCELADA sin borrar,
R7 el cliente cancela hasta 15 minutos después del inicio,
R8 el administrador cancela cualquier reserva,
R9 cancelar una clase cancela sus reservas.
