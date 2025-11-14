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

/**
 *
 * @author Jeremy
 */
public class RegistroEmpleado {
    
    
        public boolean agregar(Empleado empleado)
    {
        Date fecha;
        
        try {
            Conexion con = new Conexion();
            Connection cnx = con.obtenerConexion();
            
            fecha = empleado.getFechaInicioContrato();
            
            String query = "INSERT INTO empleado(idEmpleado,nombre,cargo,fechaInicioContrato)VALUES(?,?,?,?)";
            PreparedStatement stmt = cnx.prepareStatement(query);
            stmt.setInt(1, empleado.getIdEmpleado());
            stmt.setString(2, empleado.getNombre());
            stmt.setString(3, empleado.getCargo());
            stmt.setDate(4, new java.sql.Date(fecha.getTime()));
            
            
            stmt.executeUpdate();
            stmt.close();
            cnx.close();
            return true;
            
        } catch (SQLException e) {
            System.out.println("Error en SQL al agregar Empleado " + e.getMessage());
            return false;
        }
        
    }
        
        
        public boolean eliminar(int idEmpleado)
    {
        try {
            Conexion con = new Conexion();
            Connection cnx = con.obtenerConexion();
                   
            String query = "DELETE FROM empleado WHERE idEmpleado = ?";
            PreparedStatement stmt = cnx.prepareStatement(query);
            stmt.setInt(1, idEmpleado);
            
            
            stmt.executeUpdate();
            stmt.close();
            cnx.close();
            return true;
            
        } catch (SQLException e) {
            System.out.println("Error en SQL al eliminar Empleado " + e.getMessage());
            return false;
        }
    
    }
        
        
    
        public boolean actualizar(Empleado empleado)
    {
        try {
            Conexion con = new Conexion();
            Connection cnx = con.obtenerConexion();
            
            
            String query = "UPDATE libro set cargo = ?, WHERE idEmpleado=?";
            PreparedStatement stmt = cnx.prepareStatement(query);
            stmt.setString(1, empleado.getCargo());
            stmt.executeUpdate();
            stmt.close();
            cnx.close();
            return true;
            
        } catch (SQLException e) {
            System.out.println("Error en SQL al actualizar Empleado " + e.getMessage());
            return false;
        }
    }
        
        
    public List<Empleado> buscarTodos()
    {
        List<Empleado> lista = new ArrayList<>();
        
        try {
            Conexion con = new Conexion();
            Connection cnx = con.obtenerConexion();
            
            
            String query = "select * from empleado order by idEmpleado";
            PreparedStatement stmt = cnx.prepareStatement(query);
            
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                Empleado empleado = new Empleado();
                empleado.setIdEmpleado(rs.getInt("idEmpleado"));
                empleado.setNombre(rs.getString("nombre"));
                empleado.setCargo(rs.getString("cargo"));
                empleado.setFechaInicioContrato(rs.getDate("fechaInicioContrato"));

                
                lista.add(empleado);
                
            }
            
            rs.close();
            stmt.close();
            cnx.close();
            
            
        } catch (SQLException e) {
            System.out.println("Error en SQL al consultar Libro " + e.getMessage());
            
        }
     return lista;   
    }
         
         
    
    public Empleado buscarPorId(int idEmpleado)
    {
        Empleado empleado = new Empleado();
        
        try {
            Conexion con = new Conexion();
            Connection cnx = con.obtenerConexion();
            
//            String query = "select * from empleado where cast(idEmpleado as String) like ('%?%')";
            String query = "select * from empleado where idEmpelado=?";
            PreparedStatement stmt = cnx.prepareStatement(query);
            stmt.setInt(1, idEmpleado);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                
                empleado.setIdEmpleado(rs.getInt("idEmpleado"));
                empleado.setNombre(rs.getString("nombre"));
                empleado.setCargo(rs.getString("cargo"));
                empleado.setFechaInicioContrato(rs.getDate("fechaInicioContrato"));
     
                                
            }
            
            rs.close();
            stmt.close();
            cnx.close();
            
            
        } catch (SQLException e) {
            System.out.println("Error en SQL al consultar empleado por ID " + e.getMessage());
            
        }
        return empleado;
    }
    
}

        
    
