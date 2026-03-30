package br.com.luisfelipe.loadbalancer.strategy;

public interface LoadBalanceStrategy {
    public int getNextPort();
}
