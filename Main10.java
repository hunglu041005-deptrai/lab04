public class Main10 {
    public static void main(String[] args) {

        bai10 t = new bai10("Mr An", "Java");
        ClassRoom10 c1 = new ClassRoom10("CNTT1");
        ClassRoom10 c2 = new ClassRoom10("CNTT2", t);

        c1.display();
        c2.display();
    }
}
