package designpatterns.systematic.health.domain;

public class Patient {
    private final String id;
    private final String name;
    private final int age;
    private final BillingStrategy billingStrategy;

    public Patient(String id, String name, int age, BillingStrategy billingStrategy){
        this.id = id;
        this.name = name;
        this.age = age;
        this.billingStrategy = billingStrategy;
    }

    public double calculateBill(double amount){
        return billingStrategy.calculate(amount);
    }

    public String getId(){return id;}
    public String getName(){return name;}
    public int getAge(){return age;}
}
