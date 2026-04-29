/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.pck.myapp;

import database.pck.myapp.database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EmpleadoDAO {


    public List<Empleado> listarEmpleados() throws SQLException {
        List<Empleado> lista = new ArrayList<>();
        String sql = "SELECT id_empleado, cedula, nombre, apellido, fecha_ingreso, estado " +
                     "FROM Empleados ORDER BY apellido, nombre";

        database db = new database();
        Connection con = db.getConnection();

        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Empleado e = new Empleado();
                e.setIdEmpleado(rs.getInt("id_empleado"));
                e.setCedula(rs.getString("cedula"));
                e.setNombre(rs.getString("nombre"));
                e.setApellido(rs.getString("apellido"));
                e.setFechaIngreso(rs.getString("fecha_ingreso"));
                e.setEstado(rs.getString("estado"));
                lista.add(e);
            }
        } finally {
            db.Close();
        }
        return lista;
    }


    public Empleado buscarPorId(int idEmpleado) throws SQLException {
        Empleado e = null;
        String sql = "SELECT id_empleado, cedula, nombre, apellido, fecha_ingreso, estado " +
                     "FROM Empleados WHERE id_empleado = ?";

        database db = new database();
        Connection con = db.getConnection();

        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, idEmpleado);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                e = new Empleado();
                e.setIdEmpleado(rs.getInt("id_empleado"));
                e.setCedula(rs.getString("cedula"));
                e.setNombre(rs.getString("nombre"));
                e.setApellido(rs.getString("apellido"));
                e.setFechaIngreso(rs.getString("fecha_ingreso"));
                e.setEstado(rs.getString("estado"));
            }
        } finally {
            db.Close();
        }
        return e;
    }


    public List<Salario> obtenerSalariosAguinaldo(int idEmpleado, int anio) throws SQLException {
        List<Salario> lista = new ArrayList<>();

        String sql = "SELECT id_salario, id_empleado, anio, mes, salario_bruto " +
                     "FROM Salarios " +
                     "WHERE id_empleado = ? " +
                     "AND ( (anio = ? AND mes = 12) OR (anio = ? AND mes BETWEEN 1 AND 11) ) " +
                     "ORDER BY anio, mes";

        database db = new database();
        Connection con = db.getConnection();

        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, idEmpleado);
            ps.setInt(2, anio - 1);  
            ps.setInt(3, anio);      
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Salario s = new Salario();
                s.setIdSalario(rs.getInt("id_salario"));
                s.setIdEmpleado(rs.getInt("id_empleado"));
                s.setAnio(rs.getInt("anio"));
                s.setMes(rs.getInt("mes"));
                s.setSalarioBruto(rs.getDouble("salario_bruto"));
                lista.add(s);
            }
        } finally {
            db.Close();
        }
        return lista;
    }
}
