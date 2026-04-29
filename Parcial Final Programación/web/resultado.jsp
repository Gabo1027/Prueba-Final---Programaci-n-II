<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="model.pck.myapp.Empleado" %>
<%@ page import="model.pck.myapp.Salario" %>
<%@ page import="java.text.NumberFormat" %>
<%@ page import="java.util.Locale" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>TicoSoft S.A. – Resultado de Aguinaldo</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body { background-color: #f0f4f8; }
        .card-header-primary  { background-color: #0d6efd; color: white; }
        .card-header-success  { background-color: #198754; color: white; }
        .aguinaldo-box {
            font-size: 2rem;
            font-weight: 700;
            color: #198754;
        }
        .table-salarios thead { background-color: #e9ecef; }
    </style>
</head>
<body>

<%
    Empleado  empleado  = (Empleado)  request.getAttribute("empleado");
    List<Salario> salarios = (List<Salario>) request.getAttribute("salarios");
    Double    aguinaldo = (Double)    request.getAttribute("aguinaldo");
    Integer   anio      = (Integer)   request.getAttribute("anio");

    NumberFormat fmt = NumberFormat.getCurrencyInstance(new Locale("es", "CR"));
%>

<div class="container mt-5">
    <div class="row justify-content-center">
        <div class="col-md-9">

            <!-- Tarjeta de empleado -->
            <div class="card shadow mb-4">
                <div class="card-header card-header-primary py-3">
                    <h5 class="mb-0">TicoSoft S.A. – Resultado de Aguinaldo</h5>
                </div>
                <div class="card-body">
                    <h6 class="fw-bold">Datos del Empleado:</h6>
                    <table class="table table-sm table-bordered mb-0">
                        <tr>
                            <th width="30%">Nombre completo</th>
                            <td><%= empleado.getNombreCompleto() %></td>
                        </tr>
                        <tr>
                            <th>Cédula</th>
                            <td><%= empleado.getCedula() %></td>
                        </tr>
                        <tr>
                            <th>Fecha de ingreso</th>
                            <td><%= empleado.getFechaIngreso() %></td>
                        </tr>
                        <tr>
                            <th>Estado</th>
                            <td>
                                <span class="badge <%="ACTIVO".equals(empleado.getEstado()) ? "bg-success" : "bg-secondary"%>">
                                    <%= empleado.getEstado() %>
                                </span>
                            </td>
                        </tr>
                        <tr>
                            <th>Período consultado</th>
                            <td>Diciembre <%= anio - 1 %> – Noviembre <%= anio %></td>
                        </tr>
                    </table>
                </div>
            </div>


            <div class="card shadow mb-4">
                <div class="card-header card-header-primary py-2">
                    <h6 class="mb-0">📋 Detalle de Salarios del Período</h6>
                </div>
                <div class="card-body p-0">
                    <%
                        if (salarios == null || salarios.isEmpty()) {
                    %>
                    <div class="alert alert-warning m-3">
                        <strong>Sin datos:</strong> No se encontraron salarios registrados para este empleado
                        en el período diciembre <%= anio - 1 %> – noviembre <%= anio %>.
                    </div>
                    <%
                        } else {
                    %>
                    <table class="table table-striped table-hover table-salarios mb-0">
                        <thead>
                            <tr>
                                <th>#</th>
                                <th>Período</th>
                                <th class="text-end">Salario Bruto</th>
                            </tr>
                        </thead>
                        <tbody>
                            <%
                                int contador = 1;
                                for (Salario s : salarios) {
                            %>
                            <tr>
                                <td><%= contador++ %></td>
                                <td><%= s.getPeriodo() %></td>
                                <td class="text-end"><%= fmt.format(s.getSalarioBruto()) %></td>
                            </tr>
                            <% } %>
                        </tbody>
                        <tfoot>
                            <tr class="table-secondary fw-bold">
                                <td colspan="2">Total de meses registrados:</td>
                                <td class="text-end"><%= salarios.size() %> de 12</td>
                            </tr>
                        </tfoot>
                    </table>
                    <% } %>
                </div>
            </div>


            <div class="card shadow mb-4">
                <div class="card-header card-header-success py-2">
                    <h6 class="mb-0">💰 Aguinaldo Calculado</h6>
                </div>
                <div class="card-body text-center py-4">
                    <%
                        if (salarios == null || salarios.isEmpty()) {
                    %>
                    <p class="text-muted">No es posible calcular el aguinaldo sin salarios registrados.</p>
                    <%
                        } else {
                    %>
                    <p class="mb-1 text-muted">
                        Fórmula: promedio de los <%= salarios.size() %> salario(s) bruto(s) del período
                    </p>
                    <p class="aguinaldo-box mb-0"><%= fmt.format(aguinaldo) %></p>
                    <p class="text-muted small mt-2">
                        
                    </p>
                    <% } %>
                </div>
            </div>

            <div class="text-center mb-5">
                <a href="AguinaldoServlet" class="btn btn-secondary">
                    ← Nueva Consulta
                </a>
            </div>

        </div>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>