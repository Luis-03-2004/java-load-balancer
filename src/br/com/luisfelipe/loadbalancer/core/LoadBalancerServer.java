package br.com.luisfelipe.loadbalancer.core;

import java.net.ServerSocket; // accumulates the letters and allows us to read the entire line
import java.net.Socket; // read bytes (0,1) and convert it to char
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class LoadBalancerServer {
    private int port;
    private int maxThread;
    private ExecutorService threadManager;

    public LoadBalancerServer(int port, int maxThread) {
        this.port = port;
        this.maxThread = maxThread;
        threadManager = Executors.newFixedThreadPool(maxThread);
    }

    public void start() {
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Load Balancer starting on port " + port + "...");

            while (true) {
                // wait here till a client connect
                Socket clientSocket = serverSocket.accept();
                System.out.println("\n--- New connection received by " + clientSocket.getInetAddress() + " ---");
                // send the work to read the request and send an answer to a thread
                ClientHandler clienthandler = new ClientHandler(clientSocket);
                threadManager.execute(clienthandler);

            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
