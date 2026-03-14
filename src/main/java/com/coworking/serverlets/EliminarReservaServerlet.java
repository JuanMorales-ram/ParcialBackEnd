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
@WebServlet(name = "EliminarReservaServerlet", urlPatterns = {"/EliminarReservaServerlet"})
public class EliminarReservaServerlet extends HttpServlet {

    // Método que maneja las peticiones HTTP GET
    // Se utiliza cuando el usuario hace clic en el enlace "Eliminar"
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {

            // Se obtiene el ID de la reserva enviado desde la página JSP
            int id = Integer.parseInt(request.getParameter("id"));

            // Se establece la conexión con la base de datos
            Connection conn = ConexionDB.conectar();

            // Consulta SQL para eliminar la reserva según su ID
            String sql = "DELETE FROM reservas WHERE id = ?";

            // PreparedStatement se usa para ejecutar consultas parametrizadas
            // Esto ayuda a prevenir inyección SQL
            PreparedStatement ps = conn.prepareStatement(sql);

            // Se asigna el valor del ID al parámetro de la consulta
            ps.setInt(1, id);

            // Se ejecuta la consulta para eliminar el registro
            ps.executeUpdate();

            // Se cierra la conexión con la base de datos
            conn.close();

        } catch (Exception e) {

            // En caso de error se muestra el mensaje en la consola del servidor
            System.out.println("Error al eliminar reserva: " + e.getMessage());

        }

        // Redirige nuevamente al servlet que lista las reservas
        // para mostrar la tabla actualizada
        response.sendRedirect("ListaReservasServerlet");

    }

    @Override
    public String getServletInfo() {
        return "Servlet encargado de eliminar reservas de la base de datos";
    }
}
