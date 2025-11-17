/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Jeremy
 */
public class Insumo {
    
    private int idInsumo, cantInsumo, costo;
    private String nombre;

    public Insumo() {
    }

    public Insumo(int idInsumo, int cantInsumo, int costo, String nombre) {
        this.idInsumo = idInsumo;
        this.cantInsumo = cantInsumo;
        this.costo = costo;
        this.nombre = nombre;
    }

    public int getIdInsumo() {
        return idInsumo;
    }

    public void setIdInsumo(int idInsumo) {
        this.idInsumo = idInsumo;
    }

    public int getCantInsumo() {
        return cantInsumo;
    }

    public void setCantInsumo(int cantInsumo) {
        this.cantInsumo = cantInsumo;
    }

    public int getCosto() {
        return costo;
    }

    public void setCosto(int costo) {
        this.costo = costo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return "Insumo{" + "idInsumo=" + idInsumo + ", cantInsumo=" + cantInsumo + ", costo=" + costo + ", nombre=" + nombre + '}';
    }


    
    
}
