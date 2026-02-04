public class Student7 {
    private String id;
    private String name;
    private bai7 address;

    public Student7(String id, String name, bai7 address) {
        this.id = id;
        this.name = name;
        this.address = address;
    }

    public void display() {
        System.out.print("ID: " + id + ", Name: " + name + ", Address: ");
        address.display();
        System.out.println();
    }
}
