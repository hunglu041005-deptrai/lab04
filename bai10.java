public class bai10 {
    private String name;
    private String specialization;

    public bai10(String name, String specialization) {
        this.name = name;
        this.specialization = specialization;
    }

    public void display() {
        System.out.print(name + " - " + specialization);
    }
}
