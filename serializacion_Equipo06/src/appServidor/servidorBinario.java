/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package appServidor;

import java.io.DataInputStream;
import java.net.Socket;
import java.util.Date;
import socket.conexionSocket;

/**
 *
 * @author Emmanuel Chaires
 */
public class servidorBinario {
    public static void main(String[] args) throws Exception {

        conexionSocket conexion = new conexionSocket(6000);
        Socket socket = conexion.crearServidor().accept();

        DataInputStream in = new DataInputStream(socket.getInputStream());

        long inicio = System.nanoTime();

        for (int i = 0; i < 5; i++) {

            byte[] clave = new byte[6];
            byte[] nombre = new byte[30];
            byte[] marca = new byte[30];

            in.readFully(clave);
            in.readFully(nombre);
            double precio = in.readDouble();
            int cantidad = in.readInt();
            in.readFully(marca);
            long fecha = in.readLong();

            System.out.println("----- Producto Binario -----");
            System.out.println("Clave: " + new String(clave).trim());
            System.out.println("Nombre: " + new String(nombre).trim());
            System.out.println("Precio: $" + precio);
            System.out.println("Cantidad: " + cantidad);
            System.out.println("Marca: " + new String(marca).trim());
            System.out.println("Fecha (epoch): " + fecha);
            System.out.println("Fecha normal: " + new Date(fecha));
            System.out.println("Tamaño paquete: 86 bytes");
            System.out.println();
        }

        long fin = System.nanoTime();
        System.out.println("Tiempo total procesamiento (ms): " + (fin - inicio) / 1_000_000);

        in.close();
        socket.close();
    }
     
}
