/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TSDAO;


import TSModelo.SalarioTS;
import TSModelo.empleadoTS;
import TSconexion.Conexion;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class SalarioDAO {
    
    public List<empleadoTS> obtenerEmpleados() throws SQLException {
        List<empleadoTS> empleados = new ArrayList<>();
        
        String sql = "SELECT id_empleado, cedula, nombre, apellido "
                + "FROM Empleados "
                + "WHERE estado = 'ACTIVO'";
        
        Connection conn = Conexion.getConexion();
        if (conn == null) {
            throw new SQLException("La Conexion con la base de datos no se logro");
        }
        
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        
        while (rs.next()) {
            empleadoTS empleado = new empleadoTS(
            rs.getInt("id_empleado"),
            rs.getString("cedula"),
            rs.getString("nombre"),
            rs.getString("apellido")
            );
            
            empleados.add(empleado);
        }

        return empleados;
    }
            
    public List<SalarioTS> obtenerSalariosAguinaldo(int idEmpleado, int anio) throws SQLException {
        List<SalarioTS> salarios = new ArrayList<>();

        String sql = "SELECT id_salario, id_empleado, anio, mes, salario_bruto "
                   + "FROM Salarios "
                   + "WHERE id_empleado = ? "
                   + "AND ((anio = ? AND mes = 12) OR (anio = ? AND mes BETWEEN 1 AND 11)) "
                   + "ORDER BY anio, mes";

        Connection con = Conexion.getConexion();

        if (con == null) {
            throw new SQLException("No se pudo conectar a la base de datos.");
        }

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, idEmpleado);
        ps.setInt(2, anio - 1);
        ps.setInt(3, anio);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
           
            SalarioTS salario;
            salario = new SalarioTS(
                    rs.getInt("id_salario"),
                    rs.getInt("id_empleado"),
                    rs.getInt("anio"),
                    rs.getInt("mes"),
                    rs.getDouble("salario_bruto")
            );
            salarios.add(salario);
        }

       
        return salarios;
    }
}
