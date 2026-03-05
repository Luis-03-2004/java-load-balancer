package br.com.luisfelipe.loadbalancer.core;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.Socket;

public class ClientHandler implements Runnable {
   private Socket socket;

   public ClientHandler(Socket socket) {
      this.socket = socket;
   }

   @Override
   public void run() {
      try {

         System.out.println("You are being received by thread: " + Thread.currentThread().getName() + "\n");
         int portSocketId = socket.getPort();
         System.out.println("The client that are being processed is: " + portSocketId + "\n");
         // 1. prepare the socket to read the data from a client
         BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

         // Read the http request line by line
         String line;
         while ((line = in.readLine()) != null && !line.isEmpty()) {
            // Print the true request on the terminal
            System.out.println(line);
         }

         // 2. Prepare the socket to write an answer to the client
         // If we dont answer the client will refresh forever
         OutputStream out = socket.getOutputStream();
         String httpResponse = "HTTP/1.1 200 OK\r\n\r\nHello World From the Server!";
         out.write(httpResponse.getBytes("UTF-8"));
         socket.close();

      } catch (Exception e) {
         e.printStackTrace();
      }

   }
}
