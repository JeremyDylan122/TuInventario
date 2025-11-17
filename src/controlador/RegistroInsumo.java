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
import java.util.List;
import modelo.Insumo;

/**
 *
 * @author Jeremy
 */
public class RegistroInsumo {
    
    
    
    
        
    
        public boolean agregar(Insumo insumo)
    {
        
        try {
            Conexion con = new Conexion();
            Connection cnx = con.obtenerConexion();
            
            
            String query = "INSERT INTO insumo(nombre,cantInsumo,costo)VALUES(?,?,?)";
            PreparedStatement stmt = cnx.prepareStatement(query);
            stmt.setString(1, insumo.getNombre());
            stmt.setInt(2, insumo.getCantInsumo());
            stmt.setInt(3, insumo.getCosto());
            
            
            stmt.executeUpdate();
            stmt.close();
            cnx.close();
            return true;
            
        } catch (SQLException e) {
            System.out.println("Error en SQL al agregar Insumo " + e.getMessage());
            return false;
        }
        
    }
        
        
        public boolean eliminar(int idInsumo)
    {
        try {
            Conexion con = new Conexion();
            Connection cnx = con.obtenerConexion();
                   
            String query = "DELETE FROM empleado WHERE idInsumo = ?";
            PreparedStatement stmt = cnx.prepareStatement(query);
            stmt.setInt(1, idInsumo);
            
            
            stmt.executeUpdate();
            stmt.close();
            cnx.close();
            return true;
            
        } catch (SQLException e) {
            System.out.println("Error en SQL al eliminar Empleado " + e.getMessage());
            return false;
        }
    
    }
        
        
    
        public boolean actualizar(Insumo insumo)
    {
        try {
            Conexion con = new Conexion();
            Connection cnx = con.obtenerConexion();
            
            
            String query = "UPDATE insumo set cantInsumo = ?, costo = ? WHERE idInsumo=?";
            PreparedStatement stmt = cnx.prepareStatement(query);
            stmt.setInt(1, insumo.getCantInsumo());
            stmt.setInt(2, insumo.getCosto());
            stmt.executeUpdate();
            stmt.close();
            cnx.close();
            return true;
            
        } catch (SQLException e) {
            System.out.println("Error en SQL al actualizar Insumo " + e.getMessage());
            return false;
        }
    }
        
        
    public List<Insumo> buscarTodos()
    {
        List<Insumo> lista = new ArrayList<>();
        
        try {
            Conexion con = new Conexion();
            Connection cnx = con.obtenerConexion();
            
            
            String query = "select * from insumo order by idInsumo";
            PreparedStatement stmt = cnx.prepareStatement(query);
            
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                Insumo insum = new Insumo();
                insum.setIdInsumo(rs.getInt("idInsumo"));
                insum.setNombre(rs.getString("nombre"));
                insum.setCantInsumo(rs.getInt("cantInsumo"));
                insum.setCosto(rs.getInt("costo"));

                
                lista.add(insum);
                
            }
            
            rs.close();
            stmt.close();
            cnx.close();
            
            
        } catch (SQLException e) {
            System.out.println("Error en SQL al consultar insumo " + e.getMessage());
            
        }
     return lista;   
    }
         
         
    
    public Insumo buscarPorId(int idInsumo)
    {
        Insumo insumo = new Insumo();
        
        try {
            Conexion con = new Conexion();
            Connection cnx = con.obtenerConexion();
            
            String query = "select * from insumo where idInsumo=?";
            PreparedStatement stmt = cnx.prepareStatement(query);
            stmt.setInt(1, idInsumo);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                
                insumo.setIdInsumo(rs.getInt("idInsumo"));
                insumo.setNombre(rs.getString("nombre"));
                insumo.setCantInsumo(rs.getInt("cantInsumo"));
                insumo.setCosto(rs.getInt("costo"));
     
                                
            }
            
            rs.close();
            stmt.close();
            cnx.close();
            
            
        } catch (SQLException e) {
            System.out.println("Error en SQL al consultar empleado por ID " + e.getMessage());
            
        }
        return insumo;
    }

        
    
}
