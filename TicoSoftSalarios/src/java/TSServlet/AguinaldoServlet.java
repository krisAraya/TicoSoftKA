/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package TSServlet;

import TSDAO.SalarioDAO;
import TSModelo.SalarioTS;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author 34977
 */
@WebServlet(name = "AguinaldoServlet", urlPatterns = {"/AguinaldoServlet"})
public class AguinaldoServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            int idEmpleado = Integer.parseInt(request.getParameter("idEmpleado"));
            int anio = Integer.parseInt(request.getParameter("anio"));

            SalarioDAO dao = new SalarioDAO();
            List<SalarioTS> salarios = dao.obtenerSalariosAguinaldo(idEmpleado, anio);

            double total = 0;

            for (SalarioTS salario : salarios) {
                total += salario.getSalarioBruto();
            }

            double aguinaldo = 0;

            if (!salarios.isEmpty()) {
                aguinaldo = total / salarios.size();
            } else {
                request.setAttribute("mensaje", "No hay salarios registrados para ese periodo.");
            }

            request.setAttribute("salarios", salarios);
            request.setAttribute("aguinaldo", aguinaldo);
            request.setAttribute("idEmpleado", idEmpleado);
            request.setAttribute("anio", anio);

        } catch (NumberFormatException e) {
            request.setAttribute("error", "Debe ingresar un empleado y un año validos.");
        } catch (SQLException e) {
            request.setAttribute("error", "Error al consultar la base de datos: " + e.getMessage());
        }

        request.getRequestDispatcher("home.jsp").forward(request, response);
    }
}
  
