package designpatterns.systematic.health.domain;

public class PatientBuilder {
    private String id;
    private String name;
    private int age;
    private BillingStrategy billingStrategy;

    public PatientBuilder withId(String id){
        this.id = id;
        return this;
    }

    public PatientBuilder withName(String name){
        this.name = name;
        return this;
    }

    public PatientBuilder withAge(int age){
        this.age = age;
        return this;
    }

    public PatientBuilder withBillingStrategy(BillingStrategy billingStrategy){
        this.billingStrategy = billingStrategy;
        return this;
    }

    public Patient buildPatient(){
        if (id == null || billingStrategy == null){
            throw new IllegalStateException("Id or Billing Strategy may not be null in PatientBuilder");
        }
        return new Patient(id, name, age, billingStrategy);
    }
}
