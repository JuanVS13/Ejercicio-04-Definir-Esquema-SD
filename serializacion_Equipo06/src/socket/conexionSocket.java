/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package socket;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

/**
 *
 * @author Juan Valencia
 */
public class conexionSocket {
    
    private int puerto;

    public conexionSocket(int puerto) {
        this.puerto = puerto;
    }

    public ServerSocket crearServidor() throws IOException {
        return new ServerSocket(puerto);
    }

    public Socket conectar(String host) throws IOException {
        return new Socket(host, puerto);
    } 
}
