<%-- 
    Document   : reservas
    Created on : 13/03/2026, 6:47:39 p. m.
    Author     : juand
--%>

<%@page import="java.util.List"%>
<%@page import="com.coworking.modelo.Reserva"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!-- 
    Página JSP encargada de mostrar la lista de reservas registradas
    en la base de datos. Los datos son enviados desde el servlet
    ListaReservasServerlet mediante un atributo llamado "reservas".
-->

<!DOCTYPE html>
<html>
    <head>
        <!-- Configuración de caracteres para soportar acentos -->
        <meta charset="UTF-8">

        <!-- Título que aparecerá en la pestaña del navegador -->
        <title>Lista de Reservas</title>
    </head>

    <body>

        <!-- Título principal de la página -->
        <h2>Lista de Reservas</h2>

        <!-- Tabla donde se mostrarán todas las reservas -->
        <table border="1">

            <!-- Encabezados de la tabla -->
            <tr>
                <th>ID</th>
                <th>Nombre</th>
                <th>Fecha</th>
                <th>Espacio</th>
                <th>Duración</th>
                <th>Acción</th>
            </tr>

            <%
                // Se obtiene la lista de reservas enviada desde el servlet
                List<Reserva> reservas = (List<Reserva>) request.getAttribute("reservas");

                // Se recorre la lista para mostrar cada reserva en la tabla
                for (Reserva r : reservas) {
            %>

            <tr>
                <!-- Se muestran los datos de cada reserva usando getters -->
                <td><%= r.getId()%></td>
                <td><%= r.getNombre()%></td>
                <td><%= r.getFecha()%></td>
                <td><%= r.getEspacio()%></td>
                <td><%= r.getDuracion()%></td>

                <td>
                    <!-- 
                        Enlace que envía el ID de la reserva al servlet 
                        encargado de eliminar el registro de la base de datos
                    -->
                    <a href="EliminarReservaServerlet?id=<%= r.getId()%>">Eliminar</a>
                </td>
            </tr>

            <%
                }
            %>

        </table>

        <br>

        <!-- Enlace para regresar al formulario de registro de reservas -->
        <a href="index.html">Volver</a>

    </body>
</html>