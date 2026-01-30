package designpatterns.systematic.health.controller;

import designpatterns.systematic.health.domain.Patient;
import designpatterns.systematic.health.facade.PatientFacade;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PatientController {

    private final PatientFacade facade;

    public PatientController(PatientFacade facade){
        this.facade = facade;
    }

    @GetMapping("/patient/regular")
    public Patient registerRegularPatient(@RequestParam String id){
        return facade.registerRegularPatient(id);
    }

    @GetMapping("/patient/insured")
    public Patient registerInsuredPatient(@RequestParam String id){
        return facade.registerInsuredPatient(id);
    }

    @GetMapping("/patients/bill")
    public String calculateCombinedBill(@RequestParam String id1,
                                        @RequestParam String id2,
                                        @RequestParam double amount){

        Patient regularPatient = facade.registerRegularPatient(id1);
        Patient insuredPatient = facade.registerInsuredPatient(id2);

        double combinedBill = regularPatient.calculateBill(amount)
                + insuredPatient.calculateBill(amount);

        return "The combined bill for patients: "
                + regularPatient.getId() + ", "
                + insuredPatient.getId() + " is "
                + combinedBill;
    }

}
