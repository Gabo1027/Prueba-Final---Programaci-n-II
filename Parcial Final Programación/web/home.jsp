<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="model.pck.myapp.Empleado" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>TicoSoft S.A. – Cálculo de Aguinaldo</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body { background-color: #f0f4f8; }
        .card-header { background-color: #0d6efd; color: white; }
        .brand-title { font-size: 1.4rem; font-weight: 700; }
    </style>
</head>
<body>

<div class="container mt-5">
    <div class="row justify-content-center">
        <div class="col-md-7">

           
            <div class="card shadow">
                <div class="card-header text-center py-3">
                    <p class="mb-0 brand-title">🏢 TicoSoft S.A.</p>
                    <p class="mb-0">Módulo de Recursos Humanos – Cálculo de Aguinaldo</p>
                </div>

                <div class="card-body p-4">

                    
                    <%
                        String error = (String) request.getAttribute("error");
                        if (error != null && !error.isEmpty()) {
                    %>
                    <div class="alert alert-danger" role="alert">
                        <strong>Error:</strong> <%= error %>
                    </div>
                    <% } %>

                    
                    <form action="AguinaldoServlet" method="post">

                        
                        <div class="mb-3">
                            <label for="idEmpleado" class="form-label fw-bold">Empleado:</label>
                            <select name="idEmpleado" id="idEmpleado" class="form-select" required>
                                <option value="">-- Seleccione un empleado --</option>
                                <%
                                    List<Empleado> empleados = (List<Empleado>) request.getAttribute("empleados");
                                    if (empleados != null) {
                                        for (Empleado emp : empleados) {
                                %>
                                <option value="<%= emp.getIdEmpleado() %>">
                                    <%= emp.getNombreCompleto() %> (Cédula: <%= emp.getCedula() %>)
                                </option>
                                <%      }
                                    } %>
                            </select>
                        </div>

                       
                        <div class="mb-3">
                            <label for="anio" class="form-label fw-bold">Año de cálculo:</label>
                            <input type="number" name="anio" id="anio" class="form-control"
                                   min="2000" max="2099"
                                   value="<%= request.getAttribute("anioActual") != null ? request.getAttribute("anioActual") : 2025 %>"
                                   required>
                            <div class="form-text">
                                Se consultará: diciembre del año anterior + enero a noviembre del año indicado.
                            </div>
                        </div>

                        <div class="d-grid">
                            <button type="submit" class="btn btn-primary btn-lg">
                                Calcular Aguinaldo
                            </button>
                        </div>
                    </form>
                </div><!-- /card-body -->

                <div class="card-footer text-muted text-center small">
                    Recursos Humanos
                </div>
            </div><!-- /card -->

        </div>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
