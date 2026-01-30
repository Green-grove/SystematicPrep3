package designpatterns.systematic.health;

import designpatterns.systematic.health.facade.PatientFacade;

public class classicManualMain {
    public static void main(String[] args) {
        PatientFacade patientFacade = new PatientFacade();

        patientFacade.registerRegularPatient("001");
        patientFacade.registerInsuredPatient("002");
    }
}
