
Proyecto: Sistema de Reservas Coworking

# Tecnologías:
- Java JDK 21
- NetBeans 24
- Apache Tomcat 11 (puerto 8081)
- Java Servlets
- HTML
- JDBC (version 9.5.0) 
- MySQL (puerto 3306)

# Implementación Principales Funcionalidades:

- index.html → formulario de reservas

- reservas.jsp → visualización de reservas

- Reserva.java → modelo que representa la entidad Reserva y contiene los atributos, constructores, getters y setters utilizados para manipular los datos de las reservas.

- ReservaServerlet.java → servlet encargado de procesar el registro de nuevas reservas, recibir los datos del formulario, validar los campos e insertar la información en la base de datos.

- ListaReservasServerlet.java → servlet responsable de consultar todas las reservas almacenadas en la base de datos y enviarlas a la página reservas.jsp para su visualización.

- EliminarReservaServerlet.java → servlet encargado de eliminar una reserva específica de la base de datos a partir del ID recibido desde la lista de reservas.

- ConexionDB.java → clase utilitaria encargada de establecer la conexión entre la aplicación y la base de datos MySQL mediante JDBC.

# Funcionalidades
- Crear una nueva reserva
- Ver listado de reservas registradas
- Eliminar reservas existentes

# Ejecución:

1. Clonar repositorio
2. Abrir proyecto en NetBeans 24
3. Configurar servidor Tomcat 11
4. Verificar conexión a MySQL
5. Ejecutar el proyecto 

# URL: http://localhost:8081/ReservaCoworkingJuanMorales/index.html

