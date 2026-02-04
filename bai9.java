public class bai9 {
    private String brand;
    private double speed;

    public bai9(String brand, double speed) {
        this.brand = brand;
        this.speed = speed;
    }

    public void display() {
        System.out.print(brand + " - " + speed + "GHz");
    }
}
