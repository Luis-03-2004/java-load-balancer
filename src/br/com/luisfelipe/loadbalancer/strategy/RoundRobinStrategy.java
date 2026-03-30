package br.com.luisfelipe.loadbalancer.strategy;

import java.util.ArrayList;

public class RoundRobinStrategy implements LoadBalanceStrategy {
      public ArrayList<Integer> ports;
    public int pos;

    public RoundRobinStrategy(ArrayList<Integer> ports){
        this.ports = ports;
        this.pos=0;
    }
    public int getNextPort(){
        int currentPos = pos;
        pos = (pos + 1) % ports.size();
        return ports.get(currentPos);
    }
}
