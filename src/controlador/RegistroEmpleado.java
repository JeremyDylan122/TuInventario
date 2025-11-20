/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import bd.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import modelo.Empleado;

public class RegistroEmpleado {

    public boolean agregar(Empleado empleado) {
        String sql = "INSERT INTO empleado (nombre_empleado, cargo_empleado, fecha_inicio_contrato) "
                   + "VALUES (?,?,?)";
        try {
            Conexion con = new Conexion();
            Connection cnx = con.obtenerConexion();

            PreparedStatement stmt = cnx.prepareStatement(sql);
            stmt.setString(1, empleado.getNombreEmpleado());
            stmt.setString(2, empleado.getCargoEmpleado());
            Date fecha = empleado.getFechaInicioContrato();
            stmt.setDate(3, new java.sql.Date(fecha.getTime()));

            stmt.executeUpdate();
            stmt.close();
            cnx.close();
            return true;
        } catch (SQLException e) {
            System.out.println("Error en SQL al agregar Empleado " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(int idEmpleado) {
        String sql = "DELETE FROM empleado WHERE id_empleado = ?";
        try {
            Conexion con = new Conexion();
            Connection cnx = con.obtenerConexion();

            PreparedStatement stmt = cnx.prepareStatement(sql);
            stmt.setInt(1, idEmpleado);

            int filas = stmt.executeUpdate();

            stmt.close();
            cnx.close();

            return (filas > 0);  

        } catch (SQLException e) {
            System.out.println("Error en SQL al eliminar Empleado " + e.getMessage());
            return false;
        }
    }

    public boolean actualizar(Empleado empleado) {
        String sql = "UPDATE empleado "
                   + "SET nombre_empleado = ?, cargo_empleado = ?, fecha_inicio_contrato = ? "
                   + "WHERE id_empleado = ?";
        try {
            Conexion con = new Conexion();
            Connection cnx = con.obtenerConexion();

            PreparedStatement stmt = cnx.prepareStatement(sql);
            stmt.setString(1, empleado.getNombreEmpleado());
            stmt.setString(2, empleado.getCargoEmpleado());
            Date fecha = empleado.getFechaInicioContrato();
            stmt.setDate(3, new java.sql.Date(fecha.getTime()));
            stmt.setInt(4, empleado.getIdEmpleado());

            stmt.executeUpdate();
            stmt.close();
            cnx.close();
            return true;
        } catch (SQLException e) {
            System.out.println("Error en SQL al actualizar Empleado " + e.getMessage());
            return false;
        }
    }

    public List<Empleado> buscarTodos() {
        List<Empleado> lista = new ArrayList<>();
        String sql = "SELECT id_empleado, nombre_empleado, cargo_empleado, fecha_inicio_contrato "
                   + "FROM empleado ORDER BY id_empleado";

        try {
            Conexion con = new Conexion();
            Connection cnx = con.obtenerConexion();

            PreparedStatement stmt = cnx.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Empleado e = new Empleado();
                e.setIdEmpleado(rs.getInt("id_empleado"));
                e.setNombreEmpleado(rs.getString("nombre_empleado"));
                e.setCargoEmpleado(rs.getString("cargo_empleado"));
                e.setFechaInicioContrato(rs.getDate("fecha_inicio_contrato"));
                lista.add(e);
            }

            rs.close();
            stmt.close();
            cnx.close();
        } catch (SQLException e) {
            System.out.println("Error en SQL al consultar Empleados " + e.getMessage());
        }

        return lista;
    }

    public Empleado buscarPorIdEmpleado(int idEmpleado) {
        Empleado empleado = null;
        String sql = "SELECT id_empleado, nombre_empleado, cargo_empleado, fecha_inicio_contrato "
                   + "FROM empleado WHERE id_empleado = ?";

        try {
            Conexion con = new Conexion();
            Connection cnx = con.obtenerConexion();

            PreparedStatement stmt = cnx.prepareStatement(sql);
            stmt.setInt(1, idEmpleado);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                empleado = new Empleado();
                empleado.setIdEmpleado(rs.getInt("id_empleado"));
                empleado.setNombreEmpleado(rs.getString("nombre_empleado"));
                empleado.setCargoEmpleado(rs.getString("cargo_empleado"));
                empleado.setFechaInicioContrato(rs.getDate("fecha_inicio_contrato"));
            }

            rs.close();
            stmt.close();
            cnx.close();
        } catch (SQLException e) {
            System.out.println("Error en SQL al consultar Empleado por ID " + e.getMessage());
        }

        return empleado;
    }
}


        
    
