public class Main1 {
    public static void main(String[] args) {
        bai1 s = new bai1();
        s.setId("SV01");
        s.setName("Hung");
        s.setScore(7.5);

        s.display();
        System.out.println("Pass: " + s.isPass());
    }
}
