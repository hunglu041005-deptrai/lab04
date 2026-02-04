public class bai4 {
    private String id;
    private String name;
    private double salary;

    public bai4(String name) {
        this.name = name;
    }

    public bai4(String id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary < 0 ? 0 : salary;
    }

    public void display() {
        System.out.println(id + " - " + name + " - " + salary);
    }
}
