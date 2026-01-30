package designpatterns.systematic.health.facade;

import designpatterns.systematic.health.domain.Patient;
import designpatterns.systematic.health.factory.PatientFactory;
import org.springframework.stereotype.Service;

@Service
public class PatientFacade {

    public Patient registerRegularPatient(String id){
        Patient patient = new PatientFactory().regularPatient(id);
        if(id == null || patient == null){
            throw new IllegalStateException("Facade cannot register null RegularPatientObject or a regular patient with null id");
        }
        System.out.println("Regular patient with id " + id + " has been registered");
        System.out.println("[LOG] Registering regular patient: " + id);
        return patient;
    }

    public Patient registerInsuredPatient(String id){
        Patient patient = new PatientFactory().insuredPatient(id);
        if(id == null || patient == null){
            throw new IllegalStateException("Facade cannot register null InsuredPatientObject or a regular patient with null id");
        }
        System.out.println("Insured patient with id " + id + " has been registered");
        System.out.println("[LOG2] Registering regular patient: " + id);
        return patient;
    }
}
