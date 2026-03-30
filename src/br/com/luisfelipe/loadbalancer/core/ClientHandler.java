package br.com.luisfelipe.loadbalancer.core;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;

public class ClientHandler implements Runnable {
   private Socket socket;
   private int backendPort;

   public ClientHandler(Socket socket, int backendPort) {
      this.socket = socket;
      this.backendPort = backendPort;
   }

   @Override
   public void run() {
      try (Socket backendSocket = new Socket("localhost", this.backendPort)){

         System.out.println("Proxy (Thread " + Thread.currentThread().getName() + ") recebendo cliente...");

        // Prepare the in/out connection from client
        InputStream clientIn = socket.getInputStream();
        OutputStream clientOut = socket.getOutputStream();
        
        // Prepare the in/out connection from backendserver
        InputStream backendIn = backendSocket.getInputStream();
        OutputStream backendOut = backendSocket.getOutputStream();

        // create our bucket from bytes
        byte[] buffer = new byte[4096];
        int bytesLidos;

        // Read bytes from clientIn and write it on backendOut
        bytesLidos = clientIn.read(buffer);
        if (bytesLidos > 0) {
            backendOut.write(buffer, 0, bytesLidos);
            backendOut.flush();
        }

        // Read what backendServer answered
        while ((bytesLidos = backendIn.read(buffer)) != -1) {
            clientOut.write(buffer, 0, bytesLidos);
            clientOut.flush();
        }

        backendSocket.close();
        socket.close();

      } catch (Exception e) {
         e.printStackTrace();
      }

   }
}
