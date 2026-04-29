/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package myemployee.pck.myapp;

import model.pck.myapp.EmpleadoDAO;  
import model.pck.myapp.Empleado;
import model.pck.myapp.Salario;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet(name = "AguinaldoServlet", urlPatterns = {"/AguinaldoServlet"})
public class AguinaldoServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private final EmpleadoDAO dao = new EmpleadoDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            List<Empleado> empleados = dao.listarEmpleados();
            request.setAttribute("empleados", empleados);
            request.setAttribute("anioActual", java.time.Year.now().getValue());
            request.getRequestDispatcher("/home.jsp").forward(request, response);

        } catch (SQLException e) {
            request.setAttribute("error", "Error al conectar con la base de datos: " + e.getMessage());
            request.getRequestDispatcher("/error.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String idParam   = request.getParameter("idEmpleado");
        String anioParam = request.getParameter("anio");

        if (idParam == null || idParam.isEmpty() ||
            anioParam == null || anioParam.isEmpty()) {
            request.setAttribute("error", "Debe seleccionar un empleado y un año.");
            recargarFormulario(request, response);
            return;
        }

        int idEmpleado, anio;
        try {
            idEmpleado = Integer.parseInt(idParam);
            anio       = Integer.parseInt(anioParam);
        } catch (NumberFormatException e) {
            request.setAttribute("error", "Parámetros inválidos.");
            recargarFormulario(request, response);
            return;
        }

        try {
            Empleado empleado = dao.buscarPorId(idEmpleado);
            if (empleado == null) {
                request.setAttribute("error", "El empleado seleccionado no existe.");
                recargarFormulario(request, response);
                return;
            }

            List<Salario> salarios = dao.obtenerSalariosAguinaldo(idEmpleado, anio);

            double aguinaldo = calcularAguinaldo(salarios);

            request.setAttribute("empleado",  empleado);
            request.setAttribute("salarios",  salarios);
            request.setAttribute("aguinaldo", aguinaldo);
            request.setAttribute("anio",      anio);
            request.getRequestDispatcher("/resultado.jsp").forward(request, response);

        } catch (SQLException e) {
            request.setAttribute("error", "Error al consultar la base de datos: " + e.getMessage());
            request.getRequestDispatcher("/error.jsp").forward(request, response);
        }
    }

    private double calcularAguinaldo(List<Salario> salarios) {
        if (salarios == null || salarios.isEmpty()) {
            return 0.0;
        }
        double total = 0.0;
        for (Salario s : salarios) {
            total += s.getSalarioBruto();
        }
        return Math.round((total / salarios.size()) * 100.0) / 100.0;
    }

    private void recargarFormulario(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            List<Empleado> empleados = dao.listarEmpleados();
            request.setAttribute("empleados", empleados);
            request.setAttribute("anioActual", java.time.Year.now().getValue());
        } catch (SQLException ignored) {}
        request.getRequestDispatcher("/home.jsp").forward(request, response);
    }
}