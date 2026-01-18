public class Medicine {
    private String name;
    private String composition;
    private int dose;
    private double price;
    private int quantity;

    public Medicine(String name, String composition, int dose) {
        this(name,composition,dose,10,0);
    }

    public Medicine(String name, String composition, int dose, double price, int quantity) {
        setName(name);
        setComposition(composition);
        setDose(dose);
        setPrice(price);
        setQuantity(quantity);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getComposition() {
        return composition;
    }

    public void setComposition(String composition) {
        this.composition = composition;
    }

    public int getDose() {
        return dose;
    }

    public void setDose(int dose) {
        if(dose>1000){
            this.dose = dose;
        }
        else {
            this.dose = 1000;
        }
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if(price>10){
            this.price = price;
        }
        else{
            this.price = 10;
        }
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        if(quantity>0)
        this.quantity = quantity;
        else
            this.quantity = 0;
    }

    public boolean equals(Medicine otherMedicine) {
        return (this.name.equals(otherMedicine.name)) && (this.dose == otherMedicine.dose);
    }

    @Override
    public String toString() {
        return
                "name: " + name + '\n' +
                        "composition: " + composition + '\n' +
                        "dose: " + dose + "mg" + '\n'  +
                        "price: " + price + '\n' +
                        "quantity: " + quantity;
    }
}
