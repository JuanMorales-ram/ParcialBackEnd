/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.coworking.serverlets;

import com.coworking.util.ConexionDB;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.sql.Connection;
import java.sql.PreparedStatement;

/**
 *
 * @author juand
 */
@WebServlet(name = "ReservaServerlet", urlPatterns = {"/ReservaServerlet"})
public class ReservaServerlet extends HttpServlet {

    // Método que procesa el envío del formulario (método POST)
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Obtener los datos enviados desde el formulario HTML
        String nombre = request.getParameter("nombre");
        String fecha = request.getParameter("fecha");
        String espacio = request.getParameter("espacio");
        String duracion = request.getParameter("duracion");

        // Configurar la respuesta para que sea HTML
        response.setContentType("text/html;charset=UTF-8");

        // PrintWriter permite enviar contenido HTML al navegador
        PrintWriter out = response.getWriter();

        try {

            //  VALIDACIÓN: verificar que ningún campo del formulario esté vacío
            if (nombre == null || nombre.trim().isEmpty() ||
                fecha == null || fecha.trim().isEmpty() ||
                espacio == null || espacio.trim().isEmpty() ||
                duracion == null || duracion.trim().isEmpty()) {

                // Mostrar mensaje de error si algún campo está vacío
                out.println("<h3 style='color:red;'>Error: Todos los campos son obligatorios.</h3>");
                out.println("<a href='index.html'>Volver</a>");
                return;
            }

            // Variable que almacenará la duración convertida a número
            int duracionInt;

            try {
                // Convertir la duración (String) a número entero
                duracionInt = Integer.parseInt(duracion);

                // Validar que la duración sea mayor que cero
                if (duracionInt <= 0) {
                    out.println("<h3 style='color:red;'>Error: La duración debe ser un número positivo mayor a 0.</h3>");
                    out.println("<a href='index.html'>Volver</a>");
                    return;
                }

            } catch (NumberFormatException e) {

                // Error si el usuario escribe algo que no sea un número
                out.println("<h3 style='color:red;'>Error: La duración debe ser un número válido.</h3>");
                out.println("<a href='index.html'>Volver</a>");
                return;
            }

            // Conexión a la base de datos
            Connection conn = ConexionDB.conectar();

            // Consulta SQL para insertar una nueva reserva
            String sql = "INSERT INTO reservas(nombre, fecha, espacio, duracion) VALUES (?, ?, ?, ?)";

            // PreparedStatement permite ejecutar consultas parametrizadas
            PreparedStatement ps = conn.prepareStatement(sql);

            // Asignar valores del formulario a los parámetros de la consulta
            ps.setString(1, nombre);
            ps.setString(2, fecha);
            ps.setString(3, espacio);
            ps.setInt(4, duracionInt);

            // Ejecutar la consulta de inserción
            ps.executeUpdate();

            // Mensaje que se muestra cuando la reserva se guarda correctamente
            out.println("<h2 style='color:green;'>Reserva guardada correctamente</h2>");
            out.println("<a href='index.html'>Volver</a>");

        } catch (Exception e) {

            // Manejo de errores generales (por ejemplo errores de conexión o SQL)
            out.println("<h2 style='color:red;'>Error al guardar la reserva</h2>");
            out.println("<p>" + e.getMessage() + "</p>");
            out.println("<a href='index.html'>Volver</a>");

        }
    }

    // Método que devuelve una descripción del servlet
    @Override
    public String getServletInfo() {
        return "Servlet para registrar reservas";
    }
}

   




   


