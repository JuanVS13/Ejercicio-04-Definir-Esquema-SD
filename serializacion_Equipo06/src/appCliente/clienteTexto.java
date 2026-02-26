/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package appCliente;

import java.io.BufferedWriter;
import java.io.OutputStreamWriter;
import java.net.Socket;
import java.text.SimpleDateFormat;
import java.util.Date;
import modelo.Producto;
import socket.conexionSocket;

/**
 *
 * @author Juan Valencia, Ana Lila
 */

public class clienteTexto {

    public static void main(String[] args) throws Exception {

        conexionSocket conexion = new conexionSocket(5000);
        Socket socket = conexion.conectar("localhost");

        BufferedWriter writer = new BufferedWriter(
                new OutputStreamWriter(socket.getOutputStream())
        );

        String[] nombres = {"Laptop","Mouse","Teclado","Monitor","Audifonos"};
        String[] marcas = {"HP","Logitech","Redragon","LG","Sony"};
        double[] precios = {15000,450,900,3000,1200};
        int[] cantidades = {4,10,6,3,8};

        SimpleDateFormat formato = new SimpleDateFormat("yyyy-MM-dd");

        StringBuilder xml = new StringBuilder();

        xml.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");
        xml.append("<productos>\n");

        for (int i = 0; i < 5; i++) {

            Producto p = new Producto(
                    "P00" + (i + 1),
                    nombres[i],
                    precios[i],
                    cantidades[i],
                    marcas[i],
                    new Date()
            );

            xml.append("  <producto>\n");
            xml.append("    <clave>").append(p.clave).append("</clave>\n");
            xml.append("    <nombre>").append(p.nombre).append("</nombre>\n");
            xml.append("    <precio>").append(p.precio).append("</precio>\n");
            xml.append("    <cantidad>").append(p.cantidad).append("</cantidad>\n");
            xml.append("    <marca>").append(p.marca).append("</marca>\n");
            xml.append("    <fechaReg>").append(formato.format(p.fechaReg)).append("</fechaReg>\n");
            xml.append("  </producto>\n");
        }

        xml.append("</productos>");

        writer.write(xml.toString());
        writer.flush();

        System.out.println("XML enviado:\n" + xml);

        writer.close();
        socket.close();
    }
}
