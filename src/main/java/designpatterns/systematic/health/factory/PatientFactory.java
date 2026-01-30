package designpatterns.systematic.health.factory;

import designpatterns.systematic.health.domain.Patient;
import designpatterns.systematic.health.domain.PatientBuilder;
import designpatterns.systematic.health.strategy.InsuredBillingStrategy;
import designpatterns.systematic.health.strategy.RegularBillingStrategy;

public class PatientFactory {

    public Patient regularPatient(String id){
        return new PatientBuilder()
                .withId(id)
                .withName("Regular Patient")
                .withAge(20)
                .withBillingStrategy(new RegularBillingStrategy())
                .buildPatient();
    }

    public Patient insuredPatient(String id){
        return new PatientBuilder()
                .withId(id)
                .withName("Insured Patient")
                .withAge(40)
                .withBillingStrategy(new InsuredBillingStrategy())
                .buildPatient();
    }
}
