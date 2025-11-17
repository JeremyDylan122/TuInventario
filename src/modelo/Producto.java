/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Jeremy
 */
public class Producto {
    
    private int idProducto, cantProducto, precio;
    private String nombre, estilo;
    private boolean disponible;

    public Producto() {
    }

    public Producto(int idProducto, int cantProducto, int precio, String nombre, String estilo, boolean disponible) {
        this.idProducto = idProducto;
        this.cantProducto = cantProducto;
        this.precio = precio;
        this.nombre = nombre;
        this.estilo = estilo;
        this.disponible = disponible;
    }

    public int getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(int idProducto) {
        this.idProducto = idProducto;
    }

    public int getCantProducto() {
        return cantProducto;
    }

    public void setCantProducto(int cantProducto) {
        this.cantProducto = cantProducto;
    }

    public int getPrecio() {
        return precio;
    }

    public void setPrecio(int precio) {
        this.precio = precio;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEstilo() {
        return estilo;
    }

    public void setEstilo(String estilo) {
        this.estilo = estilo;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean dispobible) {
        this.disponible = dispobible;
    }

    @Override
    public String toString() {
        return "Producto{" + "idProducto=" + idProducto + ", cantProducto=" + cantProducto + ", precio=" + precio + ", nombre=" + nombre + ", estilo=" + estilo + ", disponible=" + disponible + '}';
    }
    
    
}
