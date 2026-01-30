package designpatterns.systematic.health.strategy;

import designpatterns.systematic.health.domain.Patient;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BillingStrategyTest {

    @Test
    public void regularBillingStrategyTest(){
        Patient patient = new Patient("001","Thomas Gronlund", 40, new RegularBillingStrategy());

        assertEquals(200, patient.calculateBill(200), "Failed test: RegularBillingStrategy patient calculates bill incorrectly");
    }

    @Test
    public void insuredBillingStrategyTest(){
        Patient patient = new Patient("001","Thomas Gronlund", 40, new InsuredBillingStrategy());

        assertEquals(140, patient.calculateBill(200), "Failed test: InsuredBillingStrategy patient calculates bill incorrectly");
    }
}
