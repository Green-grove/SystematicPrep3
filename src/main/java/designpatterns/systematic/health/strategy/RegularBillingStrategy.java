package designpatterns.systematic.health.strategy;

import designpatterns.systematic.health.domain.BillingStrategy;

public class RegularBillingStrategy implements BillingStrategy {
    @Override
    public double calculate(double amount){
        return amount;
    }
}
