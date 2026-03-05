package br.com.luisfelipe.loadbalancer.core;

import java.io.BufferedReader; // accumulates the letters and allows us to read the entire line
import java.io.InputStreamReader; // read bytes (0,1) and convert it to char
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class LoadBalancerServer {
    private int port;

    public LoadBalancerServer(int port) {
        this.port = port;
    }

    public void start() {
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Load Balancer iniciado na porta " + port + "...");

            while (true) {
                // wait here till a client connect
                Socket clientSocket = serverSocket.accept();
                System.out.println("\n--- Nova conexão recebida de: " + clientSocket.getInetAddress() + " ---");

                // 1. prepare the socket to read the data from a client
                BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
                
                // Read the http request line by line
                String line;
                while ((line = in.readLine()) != null && !line.isEmpty()) {
                    // Print the true request on the terminal
                    System.out.println(line); 
                }

                // 2. Prepare the socket to write an answer to the client
                // If we dont answer the client will refresh forever
                OutputStream out = clientSocket.getOutputStream();
                String httpResponse = "HTTP/1.1 200 OK\r\n\r\nHello World From the Server!";
                out.write(httpResponse.getBytes("UTF-8"));

                // close the socket connection with this client
                clientSocket.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
