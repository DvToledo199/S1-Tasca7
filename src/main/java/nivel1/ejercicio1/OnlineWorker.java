package nivel1.ejercicio1;

public class OnlineWorker extends Worker{

    private static final double INTERNET_PLAN = 8.50;


    public OnlineWorker(String name, String surname, double hourlyRate) {
        super(name, surname, hourlyRate);
    }

    @Override
    public double calculateSalary(int hours) {
        double totalOnline = super.calculateSalary(hours) + INTERNET_PLAN;
        return totalOnline;
    }
}
