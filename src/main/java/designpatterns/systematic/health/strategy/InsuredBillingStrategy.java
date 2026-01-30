package designpatterns.systematic.health.strategy;

import designpatterns.systematic.health.domain.BillingStrategy;

public class InsuredBillingStrategy implements BillingStrategy{
    @Override
    public double calculate(double baseAmount){
        return 0.7 * baseAmount;
    }
}
