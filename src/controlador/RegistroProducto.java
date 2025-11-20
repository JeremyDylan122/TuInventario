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

public class RegistroProducto {

    public boolean agregar(Producto producto) {
        String sql = "INSERT INTO producto (nombre_producto, cant_producto, precio_producto, estilo_producto, disponible) "
                   + "VALUES (?,?,?,?,?)";
        try {
            Conexion con = new Conexion();
            Connection cnx = con.obtenerConexion();

            PreparedStatement stmt = cnx.prepareStatement(sql);
            stmt.setString(1, producto.getNombreProducto());
            stmt.setInt(2, producto.getCantProducto());
            stmt.setFloat(3, producto.getPrecioProducto());
            stmt.setString(4, producto.getEstiloProducto());
            stmt.setBoolean(5, producto.isDisponible());

            stmt.executeUpdate();
            stmt.close();
            cnx.close();
            return true;
        } catch (SQLException e) {
            System.out.println("Error en SQL al agregar Producto " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(int idProducto) {
        String sql = "DELETE FROM producto WHERE id_producto = ?";
        try {
            Conexion con = new Conexion();
            Connection cnx = con.obtenerConexion();

            PreparedStatement stmt = cnx.prepareStatement(sql);
            stmt.setInt(1, idProducto);

            int filas = stmt.executeUpdate(); 

            stmt.close();
            cnx.close();

            return (filas > 0);

        } catch (SQLException e) {
            System.out.println("Error en SQL al eliminar Producto " + e.getMessage());
            return false;
        }
    }

    public boolean actualizar(Producto producto) {
        String sql = "UPDATE producto "
                   + "SET nombre_producto = ?, cant_producto = ?, precio_producto = ?, "
                   + "estilo_producto = ?, disponible = ? "
                   + "WHERE id_producto = ?";
        try {
            Conexion con = new Conexion();
            Connection cnx = con.obtenerConexion();

            PreparedStatement stmt = cnx.prepareStatement(sql);
            stmt.setString(1, producto.getNombreProducto());
            stmt.setInt(2, producto.getCantProducto());
            stmt.setFloat(3, producto.getPrecioProducto());
            stmt.setString(4, producto.getEstiloProducto());
            stmt.setBoolean(5, producto.isDisponible());
            stmt.setInt(6, producto.getIdProducto());

            stmt.executeUpdate();
            stmt.close();
            cnx.close();
            return true;
        } catch (SQLException e) {
            System.out.println("Error en SQL al actualizar Producto " + e.getMessage());
            return false;
        }
    }

    public List<Producto> buscarTodos() {
        List<Producto> lista = new ArrayList<>();
        String sql = "SELECT id_producto, nombre_producto, cant_producto, precio_producto, estilo_producto, disponible "
                   + "FROM producto ORDER BY id_producto";

        try {
            Conexion con = new Conexion();
            Connection cnx = con.obtenerConexion();

            PreparedStatement stmt = cnx.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Producto p = new Producto();
                p.setIdProducto(rs.getInt("id_producto"));
                p.setNombreProducto(rs.getString("nombre_producto"));
                p.setCantProducto(rs.getInt("cant_producto"));
                p.setPrecioProducto(rs.getInt("precio_producto"));
                p.setEstiloProducto(rs.getString("estilo_producto"));
                p.setDisponible(rs.getBoolean("disponible"));
                lista.add(p);
            }

            rs.close();
            stmt.close();
            cnx.close();
        } catch (SQLException e) {
            System.out.println("Error en SQL al consultar Productos " + e.getMessage());
        }

        return lista;
    }

    public Producto buscarPorIdProducto(int idProducto) {
        Producto producto = null;
        String sql = "SELECT id_producto, nombre_producto, cant_producto, precio_producto, estilo_producto, disponible "
                   + "FROM producto WHERE id_producto = ?";

        try {
            Conexion con = new Conexion();
            Connection cnx = con.obtenerConexion();

            PreparedStatement stmt = cnx.prepareStatement(sql);
            stmt.setInt(1, idProducto);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                producto = new Producto();
                producto.setIdProducto(rs.getInt("id_producto"));
                producto.setNombreProducto(rs.getString("nombre_producto"));
                producto.setCantProducto(rs.getInt("cant_producto"));
                producto.setPrecioProducto(rs.getInt("precio_producto"));
                producto.setEstiloProducto(rs.getString("estilo_producto"));
                producto.setDisponible(rs.getBoolean("disponible"));
            }

            rs.close();
            stmt.close();
            cnx.close();
        } catch (SQLException e) {
            System.out.println("Error en SQL al consultar Producto por ID " + e.getMessage());
        }

        return producto;
    }
}

    

