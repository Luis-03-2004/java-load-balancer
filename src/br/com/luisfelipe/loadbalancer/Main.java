package br.com.luisfelipe.loadbalancer;

import br.com.luisfelipe.loadbalancer.core.LoadBalancerServer;

public class Main {
    public static void main(String[] args) {
        // Start the server on 8080 port
        int port = 8080;
        int threads = 10;
        LoadBalancerServer server = new LoadBalancerServer(port,threads);
        server.start();
    }
}
