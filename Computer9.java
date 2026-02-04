public class Computer9 {
    private String model;
    private bai9 cpu;

    public Computer9(String model, bai9 cpu) {
        this.model = model;
        this.cpu = cpu;
    }

    public void displayInfo() {
        System.out.print("Model: " + model + ", CPU: ");
        cpu.display();
        System.out.println();
    }
}
