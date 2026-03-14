/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.coworking.serverlets;

import com.coworking.modelo.Reserva;
import com.coworking.util.ConexionDB;
import jakarta.servlet.RequestDispatcher;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author juand
 */
@WebServlet(name = "ListaReservasServerlet", urlPatterns = {"/ListaReservasServerlet"})
public class ListaReservasServerlet extends HttpServlet {

   

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    
        
    List<Reserva> lista = new ArrayList<>();

    try {

        // Se establece la conexión con la base de datos
        Connection conn = ConexionDB.conectar();

        // Consulta SQL para obtener todas las reservas registradas
        String sql = "SELECT * FROM reservas";
        
        //  permite ejecutar consultas SQL simples
        Statement stmt = conn.createStatement();
        //  almacena los resultados de la consulta
        ResultSet rs = stmt.executeQuery(sql);

        while (rs.next()) {
            
            // Se crea un objeto Reserva por cada registro
            Reserva r = new Reserva();

            // Se asignan los valores obtenidos de la base de datos al objeto
            r.setId(rs.getInt("id"));
            r.setNombre(rs.getString("nombre"));
            r.setFecha(rs.getString("fecha"));
            r.setEspacio(rs.getString("espacio"));
            r.setDuracion(rs.getInt("duracion"));

            //agrega el objeto a la lista
            lista.add(r);
        }

        // Se cierra la conexión con la base de datos
        conn.close();

    } catch (Exception e) {
        e.printStackTrace();
    }

    // Se envía la lista de reservas a la página JSP mediante un atributo
    request.setAttribute("reservas", lista);

    //permite enviar los datos a la vista (reservas.jsp)
    RequestDispatcher rd = request.getRequestDispatcher("reservas.jsp");
   // Se redirige la solicitud a la página JSP para mostrar los datos
    rd.forward(request, response);
}

   

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
