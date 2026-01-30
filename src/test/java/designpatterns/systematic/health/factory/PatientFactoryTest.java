package designpatterns.systematic.health.factory;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PatientFactoryTest {

    @Test
    public void PatientFactoryProducesNoteNullPatientObjects(){
        PatientFactory patientFactory = new PatientFactory();

        assertNotNull(patientFactory.regularPatient("001"), "TestFailed: PatientFactory produced null RegularPatient object");
        assertNotNull(patientFactory.insuredPatient("002"), "TestFailed: PatientFactory produced null InsuredPatient object");
    }
}
