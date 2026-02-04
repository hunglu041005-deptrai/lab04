public class bai8Employee {
    private String id;
    private String name;

    public bai8Employee(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public void display() {
        System.out.print(id + " - " + name);
    }
}
