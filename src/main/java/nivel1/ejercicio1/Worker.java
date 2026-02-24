package nivel1.ejercicio1;

public class Worker {

    private String name;
    private String surname;
    private double hourlyRate;

    public Worker(String name, String surname, double hourlyRate){
        this.name = name;
        this.surname = surname;
        this.hourlyRate = hourlyRate;
    }

    public double calculateSalary (int hours){
        double total = hours * hourlyRate;
        return total;
    }
}
