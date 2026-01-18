import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static int menu(){
        Scanner input = new Scanner(System.in);
        System.out.println();
        System.out.println("1-Add a new medicine");
        System.out.println("2-Search for a medicine by name");
        System.out.println("3-Search for a medicine by composition");
        System.out.println("4-Sell a medicine");
        System.out.println("5-Restock a medicine");
        System.out.println("6-Display all medicines");
        System.out.println("7-Display information");
        System.out.println("9-Exit");

        System.out.print("Enter a choice: ");
        int choice = input.nextInt();
        return choice;
    }

    public static void addMedicine(Pharamacy ph){
        Scanner input = new Scanner(System.in);
        char c;
        do{
            System.out.println("Do you want to add a medicine of type prescription or overthecounter (p/o): ");
             c = input.next().charAt(0);
             if(c=='p' || c=='o'){
                 break;
             }
            System.out.println("Invalid input.");
        }while (true);
        System.out.print("Enter name of the medicine: ");
        String name  = input.next();
        System.out.print("Enter composition of the medicine: ");
        String composition  = input.next();
        System.out.print("Enter dose of the medicine: ");
        int dose  = input.nextInt();
        System.out.print("Enter price of the medicine: ");
        double price = input.nextDouble();
        System.out.print("Enter quantity of the medicine: ");
        int quantity = input.nextInt();
        if(c == 'p'){
            System.out.print("Enter the doctor specialization: ");
            String doctorSpec = input.next();
            Medicine md  = new Prescription(name.toLowerCase(),composition.toLowerCase(),dose,price,quantity,doctorSpec.toLowerCase());
            ph.addMedicine(md);
        }

        if(c == 'o'){
            System.out.print("Enter the minimum age: ");
            int minAge  = input.nextInt();
            Medicine md  = new OverTheCounter(name,composition,dose,price,quantity,minAge);
            ph.addMedicine(md);
        }
    }

    public static void searchMedByName(Pharamacy ph){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter medicine name: ");
        String name  = input.next();
        int[] arr = ph.searchByName(name.toLowerCase());
        if(arr.length == 0){
            System.out.println("No medicines exist with this name to search for");
            return;
        }
        System.out.println("All medicines with this name: ");
        for (int i = 0; i < arr.length; i++) {
            System.out.println("Medicine " + i + ":");
            System.out.println(ph.getMedicines()[i].toString());
            System.out.println();
        }
    }

    public static void searchMedByComposition(Pharamacy ph){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter medicine composition: ");
        String composition  = input.next();
        int[] arr = ph.searchByComposition(composition.toLowerCase());
        if(arr.length == 0){
            System.out.println("No medicines exist with this composition to search for");
            return;
        }
        System.out.println("All medicines with this composition: ");
        for (int i = 0; i < arr.length; i++) {
            System.out.println("Medicine " + i + ":");
            System.out.println(ph.getMedicines()[i].toString());
            System.out.println();
        }
    }

    public static void sellMedicine(Pharamacy ph){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter name of the medicine: ");
        String name = input.next();
        System.out.print("Enter dose of the medicine: ");
        int dose = input.nextInt();
        System.out.print("Enter the required quantity of the medicine: ");
        int quantity = input.nextInt();
        ph.sellMedicine(name,dose,quantity);
    }

    public static void restockMedicine(Pharamacy ph){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter name of the medicine: ");
        String name = input.next();
        System.out.print("Enter dose of the medicine: ");
        int dose = input.nextInt();
        System.out.print("Enter the required quantity of the medicine: ");
        int quantity = input.nextInt();
        if(!ph.restock(name,dose,quantity)){
            System.out.println("Medicine is not found to restock it");
        }
        else {
            System.out.println("Medicine restocked successfully");
        }
    }

    public static void displayAllMedicines(Pharamacy ph){
        System.out.println("All medicines below: ");
        for (int i = 0; i < ph.getNumberOfMedicines(); i++) {
            System.out.println("Medicine " + i + ":");
            System.out.println(ph.getMedicines()[i].toString());
            System.out.println();
        }
    }

    public static void displayPharmaInfo(Pharamacy ph){
        System.out.println("Pharmacy information:");
        System.out.println(ph.toString());
    }

    public static void main(String[] args) {
        Pharamacy ph = new Pharamacy("Oday Pharma");
        boolean running = true;
        while (running) {
            int choice = menu();
            switch (choice) {
                case 1:
                    addMedicine(ph);
                    break;
                case 2:
                    searchMedByName(ph);
                    break;
                case 3:
                    searchMedByComposition(ph);
                    break;
                case 4:
                    sellMedicine(ph);
                    break;
                case 5:
                    restockMedicine(ph);
                    break;
                case 6:
                    displayAllMedicines(ph);
                    break;
                case 7:
                    displayPharmaInfo(ph);
                    break;
                case 8:
                    System.out.println("Exiting program...");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice, try again.");
            }
        }
    }

}