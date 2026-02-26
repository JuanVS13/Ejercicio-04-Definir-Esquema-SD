/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package appCliente;

import java.io.DataOutputStream;
import java.net.Socket;
import java.util.Date;
import modelo.Producto;
import socket.conexionSocket;

/**
 *
 * @author Edith Ramirez
 */
public class clienteBinario {
    
     public static void main(String[] args) throws Exception {

        conexionSocket conexion = new conexionSocket(6000);
        Socket socket = conexion.conectar("localhost");

        DataOutputStream out = new DataOutputStream(socket.getOutputStream());

        String[] nombres = {"Laptop", "Mouse", "Teclado", "Monitor", "Audifonos"};
        String[] marcas = {"HP", "Logitech", "Redragon", "LG", "Sony"};
        double[] precios = {15000, 450, 900, 3000, 1200};
        int[] cantidades = {4, 10, 6, 3, 8};

        for (int i = 0; i < 5; i++) {

            Producto p = new Producto(
                    "P00" + (i + 1),
                    nombres[i],
                    precios[i],
                    cantidades[i],
                    marcas[i],
                    new Date()
            );

            out.writeBytes(String.format("%-6s", p.clave));
            out.writeBytes(String.format("%-30s", p.nombre));
            out.writeDouble(p.precio);
            out.writeInt(p.cantidad);
            out.writeBytes(String.format("%-30s", p.marca));
            out.writeLong(p.fechaReg.getTime());

            System.out.println("Enviado producto binario: " + p.nombre);
        }

        System.out.println("Tamaño por producto: 86 bytes");

        out.flush();
        out.close();
        socket.close();
    }
}
