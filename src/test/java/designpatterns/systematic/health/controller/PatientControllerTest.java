package designpatterns.systematic.health.controller;

import designpatterns.systematic.health.domain.Patient;
import designpatterns.systematic.health.facade.PatientFacade;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;



@WebMvcTest(PatientController.class)
public class PatientControllerTest {

    @Autowired
    private MockMvc mockMvc;
    //A fake hhtp client for testing

    @MockBean
    private PatientFacade facade;
    //A bean is the name for when spring creates an object for online use.
    //(The class that is used as a bean must be assigned with correct @smth, for
    // the fasade the correct one is @Service)

    @Test
    void registerRegularPatientUsingController() throws Exception{
        Patient patient = new Patient("001","regularPatient", 60, amount -> amount);
        when(facade.registerRegularPatient("001")).thenReturn(patient);

        mockMvc.perform(get("/patient/regular")
                        .param("id", "001"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value("001"));

    }
}
