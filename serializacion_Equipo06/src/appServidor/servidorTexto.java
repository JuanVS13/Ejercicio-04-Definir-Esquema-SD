/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package appServidor;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.StringReader;
import java.net.Socket;
import javax.xml.XMLConstants;
import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.Schema;
import javax.xml.validation.SchemaFactory;
import javax.xml.validation.Validator;
import socket.conexionSocket;

/**
 *
 * @author Edith Ramirez, Emmanuel Chaires
 */

public class servidorTexto {

    public static void main(String[] args) throws Exception {

        conexionSocket conexion = new conexionSocket(5000);
        Socket socket = conexion.crearServidor().accept();

        BufferedReader reader = new BufferedReader(
                new InputStreamReader(socket.getInputStream())
        );

        StringBuilder xmlRecibido = new StringBuilder();
        String linea;

        while ((linea = reader.readLine()) != null) {
            xmlRecibido.append(linea).append("\n");
        }

        System.out.println("XML recibido:\n" + xmlRecibido);

      
        SchemaFactory factory =
                SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI);

        Schema schema = factory.newSchema(
                new java.io.File("productos.xsd"));

        Validator validator = schema.newValidator();

        validator.validate(
                new StreamSource(new StringReader(xmlRecibido.toString()))
        );

        System.out.println("XML valido contra el esquema XSD ");

        reader.close();
        socket.close();
    }
}
