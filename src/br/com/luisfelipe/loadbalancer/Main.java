package br.com.luisfelipe.loadbalancer;

import br.com.luisfelipe.loadbalancer.backend.BackendServer;
import br.com.luisfelipe.loadbalancer.core.LoadBalancerServer;

public class Main {
    public static void main(String[] args) {

        BackendServer b1 = new BackendServer(8081);
        new Thread(b1).start();
        BackendServer b2 = new BackendServer(8082);
        new Thread(b2).start();
        // Start the server on 8080 port
        int port = 8080;
        int threads = 10;
        LoadBalancerServer server = new LoadBalancerServer(port,threads);
        server.start();
    }
}
