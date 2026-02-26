/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.util.Date;

/**
 *
 * @author Juan Valencia, Ana lila
 */
public class Producto {
    
    public String clave;
    public String nombre;
    public double precio;
    public int cantidad;
    public String marca;
    public Date fechaReg;

    public Producto(String clave, String nombre, double precio,
                    int cantidad, String marca, Date fechaReg) {
        this.clave = clave;
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
        this.marca = marca;
        this.fechaReg = fechaReg;
    }
}
