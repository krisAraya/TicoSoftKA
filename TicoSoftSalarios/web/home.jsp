<%@page import="TSModelo.SalarioTS"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%
    List<SalarioTS> salarios = (List<SalarioTS>) request.getAttribute("salarios");
    Double aguinaldo = (Double) request.getAttribute("aguinaldo");
    String mensaje = (String) request.getAttribute("mensaje");
    Object idEmpleado = request.getAttribute("idEmpleado");
    Object anio = request.getAttribute("anio");
%>

<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Calculo de Aguinaldo</title>
    </head>
    <body>
        <h1>Calculo de Aguinaldo</h1>

        <form method="post" action="AguinaldoServlet">
            <label>ID del empleado:</label>
            <input type="number" name="idEmpleado" value="<%= idEmpleado != null ? idEmpleado : "" %>" required>

            <br><br>

            <label>Año:</label>
            <input type="number" name="anio" value="<%= anio != null ? anio : "" %>" required>

            <br><br>

            <button type="submit">Calcular</button>
        </form>

        <% if (mensaje != null) { %>
            <p style="color:orange;"><%= mensaje %></p>
        <% } %>

        <% if (salarios != null && !salarios.isEmpty()) { %>
            <h2>Salarios encontrados</h2>

            <table border="1" cellpadding="5">
                <tr>
                    <th>Año</th>
                    <th>Mes</th>
                    <th>Salario bruto</th>
                </tr>

                <% for (SalarioTS salario : salarios) { %>
                    <tr>
                        <td><%= salario.getAnio() %></td>
                        <td><%= salario.getMes() %></td>
                        <td><%= salario.getSalarioBruto() %></td>
                    </tr>
                <% } %>
            </table>

            <h2>Aguinaldo calculado: <%= aguinaldo %></h2>
        <% } %>
    </body>
</html>
