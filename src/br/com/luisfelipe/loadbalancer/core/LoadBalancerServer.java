package br.com.luisfelipe.loadbalancer.core;

import br.com.luisfelipe.loadbalancer.strategy.LoadBalanceStrategy; // accumulates the letters and allows us to read the entire line
import java.net.ServerSocket; // read bytes (0,1) and convert it to char
import java.net.Socket;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class LoadBalancerServer {
    private int port;
    private int maxThread;
    private ExecutorService threadManager;
    private LoadBalanceStrategy strategy;

    public LoadBalancerServer(int port, int maxThread,ArrayList<Integer>ports, LoadBalanceStrategy strategy) {
        this.port = port;
        this.maxThread = maxThread;
        threadManager = Executors.newFixedThreadPool(maxThread);
        this.strategy = strategy;
    }

    public void start() {
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Load Balancer starting on port " + port + "...");

            while (true) {
                // wait here till a client connect
                Socket clientSocket = serverSocket.accept();
                System.out.println("\n--- New connection received by " + clientSocket.getInetAddress() + " ---");
                // send the work to read the request and send an answer to a thread
                int choosedPort = this.strategy.getNextPort();
                ClientHandler clienthandler = new ClientHandler(clientSocket,choosedPort);
                threadManager.execute(clienthandler);

            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
