public class Prescription extends Medicine{
    private String doctorSpecialization;


    public Prescription(String name, String composition, int dose, String doctorSpecialization) {
        this(name,composition,dose,10,0,doctorSpecialization);
    }

    public Prescription(String name, String composition, int dose, double price, int quantity, String doctorSpecialization) {
        super(name, composition, dose, price, quantity);
        setDoctorSpecialization(doctorSpecialization);
    }

    public String getDoctorSpecialization() {
        return doctorSpecialization;
    }

    public void setDoctorSpecialization(String doctorSpecialization) {
        this.doctorSpecialization = doctorSpecialization;
    }

    @Override
    public String toString() {
        String s;
        s = "Prescription:\n" +  super.toString() + "\ndoctor specialization: " + getDoctorSpecialization();
        return s;
    }
}
