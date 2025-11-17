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
import modelo.Producto;

/**
 *
 * @author Jeremy
 */
public class RegistroProducto {
    
    
        public boolean agregar(Producto prod){
               
        
        try {
            Conexion con = new Conexion();
            Connection cnx = con.obtenerConexion();
            
            
            String query = "INSERT INTO producto(nombre,cantProducto,precio,estilo,disponible)VALUES(?,?,?,?,?,?)";
            PreparedStatement stmt = cnx.prepareStatement(query);
            stmt.setString(1, prod.getNombre());
            stmt.setInt(2, prod.getCantProducto());
            stmt.setInt(3, prod.getPrecio());
            stmt.setString(4,prod.getEstilo());
            stmt.setBoolean(5, prod.isDisponible());
            
            stmt.executeUpdate();
            stmt.close();
            cnx.close();
            return true;
            
        } catch (SQLException e) {
            System.out.println("Error en SQL al agregar Producto " + e.getMessage());
            return false;
        }
        
    }
    
    public boolean eliminar(int idProducto)
    {
        try {
            Conexion con = new Conexion();
            Connection cnx = con.obtenerConexion();
                   
            String query = "DELETE FROM producto WHERE idProducto = ?";
            PreparedStatement stmt = cnx.prepareStatement(query);
            stmt.setInt(1, idProducto);
            
            
            stmt.executeUpdate();
            stmt.close();
            cnx.close();
            return true;
            
        } catch (SQLException e) {
            System.out.println("Error en SQL al eliminar Producto " + e.getMessage());
            return false;
        }
    }
    
//    public boolean actualizar(Producto prod)
//    {
//        try {
//            Conexion con = new Conexion();
//            Connection cnx = con.obtenerConexion();
//            
//            
//            String query = "UPDATE producto set titulo = ?,autor=?,publicacion=?,precio =?,disponible=? WHERE idLibro=?";
//            PreparedStatement stmt = cnx.prepareStatement(query);
//            stmt.setString(1, libro.getTitulo());
//            stmt.setString(2, libro.getAutor());
//            stmt.setDate(3, new java.sql.Date(libro.getPublicacion().getTime()));
//            stmt.setInt(4, libro.getPrecio());
//            stmt.setBoolean(5,libro.isDisponible());
//            stmt.setInt(6, libro.getIdLibro());
//            
//            stmt.executeUpdate();
//            stmt.close();
//            cnx.close();
//            return true;
//            
//        } catch (SQLException e) {
//            System.out.println("Error en SQL al actualizar Libro " + e.getMessage());
//            return false;
//        }
//    }
    
    
    public List<Producto> buscarTodos()
    {
        List<Producto> lista = new ArrayList<>();
        
        try {
            Conexion con = new Conexion();
            Connection cnx = con.obtenerConexion();
            
            
            String query = "select * from libro order by producto";
            PreparedStatement stmt = cnx.prepareStatement(query);
            
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                Producto prod = new Producto();
                prod.setIdProducto(rs.getInt("idProducto"));
                prod.setNombre(rs.getString("nombre"));
                prod.setCantProducto(rs.getInt("cantProducto"));
                prod.setPrecio(rs.getInt("precio"));
                prod.setEstilo(rs.getString("estilo"));
                prod.setDisponible(rs.getBoolean("disponible"));
                
                lista.add(prod);
                
            }
            
            rs.close();
            stmt.close();
            cnx.close();
            
            
        } catch (SQLException e) {
            System.out.println("Error en SQL al consultar Libro " + e.getMessage());
            
        }
     return lista;   
    }
    
    
    public Producto buscarPorId(int idProducto)
    {
        Producto prod = new Producto();
        
        try {
            Conexion con = new Conexion();
            Connection cnx = con.obtenerConexion();
            
            
            String query = "select * from producto where idProducto = ?";
            PreparedStatement stmt = cnx.prepareStatement(query);
            stmt.setInt(1, idProducto);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                
                prod.setIdProducto(rs.getInt("idProducto"));
                prod.setNombre(rs.getString("nombre"));
                prod.setCantProducto(rs.getInt("cantProducto"));
                prod.setPrecio(rs.getInt("precio"));
                prod.setEstilo(rs.getString("estilo"));
                prod.setDisponible(rs.getBoolean("disponible"));
                
            }
            
            rs.close();
            stmt.close();
            cnx.close();
            
            
        } catch (SQLException e) {
            System.out.println("Error en SQL al consultar Libro por ID " + e.getMessage());
            
        }
        return prod;
    }
    
}
    

