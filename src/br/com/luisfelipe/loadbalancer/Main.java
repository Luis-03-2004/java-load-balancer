package br.com.luisfelipe.loadbalancer;

import br.com.luisfelipe.loadbalancer.backend.BackendServer;
import br.com.luisfelipe.loadbalancer.core.LoadBalancerServer;
import br.com.luisfelipe.loadbalancer.strategy.LoadBalanceStrategy;
import br.com.luisfelipe.loadbalancer.strategy.RoundRobinStrategy;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        BackendServer b1 = new BackendServer(8081);
        new Thread(b1).start();

        BackendServer b2 = new BackendServer(8082);
        new Thread(b2).start();
        ArrayList<Integer> ports = new ArrayList<>();;
        ports.add(8081);
        ports.add(8082);
        // Start the server on 8080 port
        int port = 8080;
        int threads = 10;

        LoadBalanceStrategy strategy = new RoundRobinStrategy(ports);

        LoadBalancerServer server = new LoadBalancerServer(port,threads,ports,strategy);

        server.start();
    }
}
