public class ClassRoom10 {
    private String className;
    private bai10 teacher;

    // Constructor 1
    public ClassRoom10(String className) {
        this.className = className;
    }

    // Constructor 2 (nạp chồng)
    public ClassRoom10(String className, bai10 teacher) {
        this.className = className;
        this.teacher = teacher;
    }

    public void display() {
        System.out.print("Class: " + className);
        if (teacher != null) {
            System.out.print(", Teacher: ");
            teacher.display();
        }
        System.out.println();
    }
}
