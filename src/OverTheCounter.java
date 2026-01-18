public class OverTheCounter extends Medicine {
    private int minAge;


    public OverTheCounter(String name, String composition, int dose, int minAge) {
        this(name,composition,dose,10,0,18);
    }


    public OverTheCounter(String name, String composition, int dose, double price, int quantity, int minAge) {
        super(name, composition, dose, price, quantity);
        this.minAge = minAge;
    }

    public int getMinAge() {
        return minAge;
    }

    public void setMinAge(int minAge) {
        if(minAge>=18)
        this.minAge = minAge;
        else {
            this.minAge = 18;
        }
    }

    @Override
    public String toString() {
        String s;
        s = "Over the counter:\n" +  super.toString() + "\nminumum age: " + getMinAge();
        return s;
    }
}
