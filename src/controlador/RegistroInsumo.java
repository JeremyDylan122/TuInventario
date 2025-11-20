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

public class RegistroInsumo {

    public boolean agregar(Insumo insumo) {
        String sql = "INSERT INTO insumo (nombre_insumo, cant_insumo, costo_insumo) "
                   + "VALUES (?,?,?)";
        try {
            Conexion con = new Conexion();
            Connection cnx = con.obtenerConexion();

            PreparedStatement stmt = cnx.prepareStatement(sql);
            stmt.setString(1, insumo.getNombreInsumo());
            stmt.setInt(2, insumo.getCantInsumo());
            stmt.setFloat(3, insumo.getCostoInsumo());

            stmt.executeUpdate();
            stmt.close();
            cnx.close();
            return true;
        } catch (SQLException e) {
            System.out.println("Error en SQL al agregar Insumo " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(int idInsumo) {
        String sql = "DELETE FROM insumo WHERE id_insumo = ?";
        try {
            Conexion con = new Conexion();
            Connection cnx = con.obtenerConexion();

            PreparedStatement stmt = cnx.prepareStatement(sql);
            stmt.setInt(1, idInsumo);

            int filas = stmt.executeUpdate(); 

            stmt.close();
            cnx.close();

            return (filas > 0);

        } catch (SQLException e) {
            System.out.println("Error en SQL al eliminar Insumo " + e.getMessage());
            return false;
        }
    }

    public boolean actualizar(Insumo insumo) {
        String sql = "UPDATE insumo "
                   + "SET nombre_insumo = ?, cant_insumo = ?, costo_insumo = ? "
                   + "WHERE id_insumo = ?";
        try {
            Conexion con = new Conexion();
            Connection cnx = con.obtenerConexion();

            PreparedStatement stmt = cnx.prepareStatement(sql);
            stmt.setString(1, insumo.getNombreInsumo());
            stmt.setInt(2, insumo.getCantInsumo());
            stmt.setFloat(3, insumo.getCostoInsumo());
            stmt.setInt(4, insumo.getIdInsumo());

            stmt.executeUpdate();
            stmt.close();
            cnx.close();
            return true;
        } catch (SQLException e) {
            System.out.println("Error en SQL al actualizar Insumo " + e.getMessage());
            return false;
        }
    }

    public java.util.List<Insumo> buscarTodos() {
        java.util.List<Insumo> lista = new ArrayList<>();
        String sql = "SELECT id_insumo, nombre_insumo, cant_insumo, costo_insumo "
                   + "FROM insumo ORDER BY id_insumo";

        try {
            Conexion con = new Conexion();
            Connection cnx = con.obtenerConexion();

            PreparedStatement stmt = cnx.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Insumo i = new Insumo();
                i.setIdInsumo(rs.getInt("id_insumo"));
                i.setNombreInsumo(rs.getString("nombre_insumo"));
                i.setCantInsumo(rs.getInt("cant_insumo"));
                i.setCostoInsumo(rs.getInt("costo_insumo"));
                lista.add(i);
            }

            rs.close();
            stmt.close();
            cnx.close();
        } catch (SQLException e) {
            System.out.println("Error en SQL al consultar Insumos " + e.getMessage());
        }

        return lista;
    }

    public Insumo buscarPorIdInsumo(int idInsumo) {
        Insumo insumo = null;
        String sql = "SELECT id_insumo, nombre_insumo, cant_insumo, costo_insumo "
                   + "FROM insumo WHERE id_insumo = ?";

        try {
            Conexion con = new Conexion();
            Connection cnx = con.obtenerConexion();

            PreparedStatement stmt = cnx.prepareStatement(sql);
            stmt.setInt(1, idInsumo);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                insumo = new Insumo();
                insumo.setIdInsumo(rs.getInt("id_insumo"));
                insumo.setNombreInsumo(rs.getString("nombre_insumo"));
                insumo.setCantInsumo(rs.getInt("cant_insumo"));
                insumo.setCostoInsumo(rs.getInt("costo_insumo"));
            }

            rs.close();
            stmt.close();
            cnx.close();
        } catch (SQLException e) {
            System.out.println("Error en SQL al consultar Insumo por ID " + e.getMessage());
        }

        return insumo;
    }
}

