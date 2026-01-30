package designpatterns.systematic.health.domain;

import designpatterns.systematic.health.strategy.RegularBillingStrategy;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PatientDomainTest {

    @Test
    public void createNewPatientObject(){
        Patient patient = new Patient("001","Thomas Gronlund", 40, new RegularBillingStrategy());

        assertNotNull(patient, "Test failed: Patient should not be null");
        assertEquals(200, patient.calculateBill(200), "Test failed: Patient calculated bill incorrectly");
    }
}
