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
    
    int idInsumo;
    String nombreInsumo;
    int cantInsumo;
    float costoInsumo;
    int idEmpleado;

    public Insumo() {
    }

    public Insumo(int idInsumo, String nombreInsumo, int cantInsumo, float costoInsumo, int idEmpleado) {
        this.idInsumo = idInsumo;
        this.nombreInsumo = nombreInsumo;
        this.cantInsumo = cantInsumo;
        this.costoInsumo = costoInsumo;
        this.idEmpleado = idEmpleado;
    }

    public int getIdInsumo() {
        return idInsumo;
    }

    public void setIdInsumo(int idInsumo) {
        this.idInsumo = idInsumo;
    }

    public String getNombreInsumo() {
        return nombreInsumo;
    }

    public void setNombreInsumo(String nombreInsumo) {
        this.nombreInsumo = nombreInsumo;
    }

    public int getCantInsumo() {
        return cantInsumo;
    }

    public void setCantInsumo(int cantInsumo) {
        this.cantInsumo = cantInsumo;
    }

    public float getCostoInsumo() {
        return costoInsumo;
    }

    public void setCostoInsumo(float costoInsumo) {
        this.costoInsumo = costoInsumo;
    }

    public int getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(int idEmpleado) {
        this.idEmpleado = idEmpleado;
    }

    @Override
    public String toString() {
        return "Insumo{" + "idInsumo=" + idInsumo + ", nombreInsumo=" + nombreInsumo + ", cantInsumo=" + cantInsumo + ", costoInsumo=" + costoInsumo + ", idEmpleado=" + idEmpleado + '}';
    }


   

    
    
}
