package nivel1.ejercicio1;

public class OnsiteWorker extends Worker{

    private static int fuelAllowance = 200;


    public OnsiteWorker(String name, String surname, double hourlyRate) {
        super(name, surname, hourlyRate);
    }

    @Override
    public double calculateSalary(int hours) {
        double totalOnsite = super.calculateSalary(hours) + fuelAllowance;
        return totalOnsite;
    }
}
