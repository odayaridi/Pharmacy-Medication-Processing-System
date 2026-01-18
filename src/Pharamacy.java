import java.util.Arrays;

public class Pharamacy {
    private String name;
    private Medicine[] medicines;
    private int overTheCounterQuantity = 0;
    private int prescriptionQuantity = 0;
    private int numberOfMedicines = 0;
    private static int MaxNumberOfMedicines = 100;

    public Pharamacy(String name) {
        medicines = new Medicine[MaxNumberOfMedicines];
        setName(name);
    }

    public Medicine[] getMedicines() {
        return medicines;
    }

    public int getNumberOfMedicines() {
        return numberOfMedicines;
    }

    public static int getMaxNumberOfMedicines() {
        return MaxNumberOfMedicines;
    }

    public int getOverTheCounterQuantity() {
        return overTheCounterQuantity;
    }

    public int getPrescriptionQuantity() {
        return prescriptionQuantity;
    }

    public void setName(String name) {
        this.name = name;
    }

    public static void setMaxNumberOfMedicines(int maxNumberOfMedicines) {
        Pharamacy.MaxNumberOfMedicines = maxNumberOfMedicines;
    }

    public void addMedicine(Medicine newMedicine){
        if(numberOfMedicines == getMaxNumberOfMedicines()) {
            System.out.println("Medicine cannot be added because array is full");
            return;
        }

        boolean medicineExists = false;
        for (int i = 0; i < numberOfMedicines; i++) {
            if(medicines[i].equals(newMedicine)){
                medicineExists = true;
                break;
            }
        }
        if(medicineExists){
            System.out.println("The medicine already exists and the array will remain unchanged.");
            return;
        }
            medicines[numberOfMedicines++] = newMedicine;

            if(newMedicine instanceof OverTheCounter){
                overTheCounterQuantity++;
            }

            else {
                prescriptionQuantity++;
            }

        System.out.println("Medicine added successfully");
    }

    public void raisePrice(double percentage){
        if(percentage>0){
            for (int i = 0; i < numberOfMedicines; i++) {
                medicines[i].setPrice(medicines[i].getPrice() * ((1 + percentage / 100)));
            }
        }

        else {
            for (int i = 0; i < numberOfMedicines; i++) {
                medicines[i].setPrice(medicines[i].getPrice() * ((1 - percentage / 100)));
            }
        }
    }

    public int[] searchByName(String name){
        int[] tempArr = new int[numberOfMedicines];
        int indexArr = 0;
        for (int i = 0; i < numberOfMedicines; i++) {
            if(medicines[i].getName().equals(name)){
                tempArr[indexArr++] = i;
            }
        }

        int[] resultArr = new int[indexArr];
        for (int i = 0; i < indexArr; i++) {
            resultArr[i] = tempArr[i];
        }
        return resultArr;
    }

    public int searchByNameAndDose(String name, int dose){
        for (int i = 0; i < numberOfMedicines; i++) {
            if(medicines[i].getName().equals(name) && medicines[i].getDose()== dose){
               return i;
            }
        }
        return -1;
    }

    public int[] searchByComposition(String composition){
        int[] tempArr = new int[numberOfMedicines];
        int indexArr = 0;
        for (int i = 0; i < numberOfMedicines; i++) {
            if(medicines[i].getComposition().equals(composition)){
                tempArr[indexArr++] = i;
            }
        }

        int[] resultArr = new int[indexArr];
        for (int i = 0; i < indexArr; i++) {
            resultArr[i] = tempArr[i];
        }
        return resultArr;
    }

    public void sellMedicine(String name, int dose, int quantity){
       int medicineIndex  = searchByNameAndDose(name,dose);
       if(medicineIndex == -1){
           System.out.println("Medicine is not found.");
           return;
       }
       Medicine medicine = medicines[medicineIndex];

       if(medicine.getQuantity()<quantity){
           System.out.println("Medicine quantity is lower than requested quantity.");
           return;
        }
        medicine.setQuantity(medicine.getQuantity()-quantity);
        if(medicine instanceof OverTheCounter){
            overTheCounterQuantity-=quantity ;
        }else if(medicine instanceof Prescription){
            prescriptionQuantity-=quantity;
        }
        System.out.println("Medicine sold successfully.");

    }

    public boolean restock(String name , int dose, int quantity){
        int medicineIndex = searchByNameAndDose(name,dose);
        if(medicineIndex==-1){
            return false;
        }

        Medicine medicine = medicines[medicineIndex];
        medicine.setQuantity(medicine.getQuantity()+quantity);
        if(medicine instanceof OverTheCounter){
            overTheCounterQuantity+=quantity ;
        }else if(medicine instanceof Prescription){
            prescriptionQuantity+=quantity;
        }

        return true;
    }

    @Override
    public String toString() {
        return "Pharmacy: " + name + "\nNumber of medicines: "
                + numberOfMedicines + "\nOver the counter quantity: " +
                overTheCounterQuantity + "\nPrescription quantity: " + prescriptionQuantity;
    }
}
