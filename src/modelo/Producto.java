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
    
    int idProducto;
    String nombreProducto;
    int cantProducto;
    float precioProducto; // o double
    String estiloProducto;
    boolean disponible;
    int idEmpleado;

    public Producto() {
    }

    public Producto(int idProducto, String nombreProducto, int cantProducto, float precioProducto, String estiloProducto, boolean disponible, int idEmpleado) {
        this.idProducto = idProducto;
        this.nombreProducto = nombreProducto;
        this.cantProducto = cantProducto;
        this.precioProducto = precioProducto;
        this.estiloProducto = estiloProducto;
        this.disponible = disponible;
        this.idEmpleado = idEmpleado;
    }

    public int getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(int idProducto) {
        this.idProducto = idProducto;
    }

    public String getNombreProducto() {
        return nombreProducto;
    }

    public void setNombreProducto(String nombreProducto) {
        this.nombreProducto = nombreProducto;
    }

    public int getCantProducto() {
        return cantProducto;
    }

    public void setCantProducto(int cantProducto) {
        this.cantProducto = cantProducto;
    }

    public float getPrecioProducto() {
        return precioProducto;
    }

    public void setPrecioProducto(float precioProducto) {
        this.precioProducto = precioProducto;
    }

    public String getEstiloProducto() {
        return estiloProducto;
    }

    public void setEstiloProducto(String estiloProducto) {
        this.estiloProducto = estiloProducto;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public int getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(int idEmpleado) {
        this.idEmpleado = idEmpleado;
    }

    @Override
    public String toString() {
        return "Producto{" + "idProducto=" + idProducto + ", nombreProducto=" + nombreProducto + ", cantProducto=" + cantProducto + ", precioProducto=" + precioProducto + ", estiloProducto=" + estiloProducto + ", disponible=" + disponible + ", idEmpleado=" + idEmpleado + '}';
    }
    
    
    
    
}
