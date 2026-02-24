package nivel1.ejercicio1;

public class Main {
    public static void main(String[] args){

        Worker onlineWorker = new OnlineWorker("John", "Doe", 15.0);
        Worker onsiteWorker = new OnsiteWorker("Jane", "Smith", 15.0);

        int hoursWorked = 160;

        System.out.println("Online worker salary: " +
                onlineWorker.calculateSalary(hoursWorked));

        System.out.println("Onsite worker salary: " +
                onsiteWorker.calculateSalary(hoursWorked));



    }
}
