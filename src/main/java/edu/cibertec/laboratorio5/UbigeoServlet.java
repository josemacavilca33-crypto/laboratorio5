/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package edu.cibertec.laboratorio5;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "UbigeoServlet", urlPatterns = {"/UbigeoServlet"})
public class UbigeoServlet extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String accion = request.getParameter("accion");
        String s = "";
        String attr = "";
        if (accion.equals("DEPA")) {
            s = "SELECT iddepartamento,departamento FROM departamentos";
            attr = "id=\"depa\" onchange=\"prov()\"";
        } else if (accion.equals("PROV")) {
            String iddepartamento = request.getParameter("id");
            s = "SELECT idprovincia,provincia FROM provincias "
                    + "WHERE iddepartamento=" + iddepartamento;
            attr = "id=\"prov\" onchange=\"dist()\"";
        } else if (accion.equals("DIST")) {
            String idprovincia = request.getParameter("id");
            s = "SELECT iddistrito,distrito FROM distritos "
                    + "WHERE idprovincia=" + idprovincia;
        }
        List<Object[]> list = sql(s);
        StringBuilder result = html(list, attr);
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        out.print(result);
        out.close();
    }

    private List<Object[]> sql(String s) {
        List<Object[]> list = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection cn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/ubigeo?serverTimezone=UTC", "root",
                    "root");
            Statement st = cn.createStatement();
            ResultSet rs = st.executeQuery(s);
            list = new ArrayList<>();
            while (rs.next()) {
                Object[] fila = new Object[2];
                fila[0] = rs.getInt(1);
                fila[1] = rs.getString(2);
                list.add(fila);
            }
            cn.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return list;
    }

    private StringBuilder html(List<Object[]> list, String attr) {
        StringBuilder result = new StringBuilder();
        result.append("<select ").append(attr).append(">");
        for (Object[] f : list) {
            result.append("<option value=\"").append(f[0]).append("\">");
            result.append(f[1]);
            result.append("</option>");
        }
        result.append("</select>");
        return result;
    }
    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the +sign on the left to edit the code.">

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
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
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
