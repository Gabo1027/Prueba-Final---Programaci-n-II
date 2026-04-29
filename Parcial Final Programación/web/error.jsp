<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>TicoSoft S.A. – Error</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container mt-5">
    <div class="row justify-content-center">
        <div class="col-md-6">
            <div class="card shadow border-danger">
                <div class="card-header bg-danger text-white">
                    <h5 class="mb-0">Error del Sistema</h5>
                </div>
                <div class="card-body">
                    <p class="text-danger fw-bold">
                        <%= request.getAttribute("error") != null
                            ? request.getAttribute("error")
                            : "Ocurrió un error inesperado. Por favor intente de nuevo." %>
                    </p>
                    <a href="AguinaldoServlet" class="btn btn-primary">Volver al inicio</a>
                </div>
            </div>
        </div>
    </div>
</div>
</body>
</html>
