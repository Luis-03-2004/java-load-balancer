package br.com.luisfelipe.loadbalancer.backend;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class BackendServer implements Runnable {
    private int port;

    public BackendServer(int port){
        this.port = port;
    }

    @Override
    public void run (){
        try (ServerSocket serverSocket = new ServerSocket(this.port)) {
            while (true) {
                // wait here till a client connect
                Socket socket = serverSocket.accept();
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
                String httpResponse = "HTTP/1.1 200 OK\r\nConnection: close\r\n\r\n<h1>Ola! Voce chegou no Backend da porta " + this.port + "</h1>";
                out.write(httpResponse.getBytes("UTF-8"));
                out.flush();
                socket.close();
            }
        } catch (Exception e) {
            // TODO: handle exception
        }
    }
}
