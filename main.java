public class main {
    public static void main(String[] args) {
        Diem A = new Diem(2, 3);
        Diem B = new Diem(4, 1);
        Diem C = new Diem(5, 1);
        Diem D = new Diem(5, 4);

        TuGiac tg = new TuGiac(A, B, C, D);
        tg.hienThiTuGiac();
    }
}