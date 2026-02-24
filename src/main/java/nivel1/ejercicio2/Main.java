package nivel1.ejercicio2;

public class Main {
    @SuppressWarnings("deprecation")
    public static void main(String[] args){

        Worker onlineWorker = new OnlineWorker("John", "Doe", 15.0);
        Worker onsiteWorker = new OnsiteWorker("Jane", "Smith", 15.0);

        int hoursWorked = 160;

        System.out.println("Online worker salary: " +
                onlineWorker.calculateSalary(hoursWorked));

        System.out.println("Onsite worker salary: " +
                onsiteWorker.calculateSalary(hoursWorked));

        System.out.println("Online worker salary: " +
                ((OnlineWorker) onlineWorker).calculateSalaryOld(hoursWorked));

        System.out.println("Onsite worker salary: " +
                ((OnsiteWorker) onsiteWorker).calculateBaseSalary(hoursWorked));



    }
}
