package br.com.luisfelipe.loadbalancer.strategy;

import java.util.ArrayList;
import java.util.Random;

public class RandomStrategy implements LoadBalanceStrategy{
    public ArrayList<Integer> ports;
    private Random random;
    

    public RandomStrategy(ArrayList<Integer> ports){
        this.ports = ports;
        random = new Random();
    }
    public int getNextPort(){
        int randomPos = random.nextInt(ports.size());
        return ports.get(randomPos);
    }

}
