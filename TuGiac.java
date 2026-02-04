public class TuGiac {

    private Diem A;
    private Diem B;
    private Diem C;
    private Diem D;

    // Constructor
    public TuGiac(Diem A, Diem B, Diem C, Diem D) {
        this.A = A;
        this.B = B;
        this.C = C;
        this.D = D;
    }

    // Hiển thị tứ giác
    public void hienThiTuGiac() {
        System.out.print("Tu giac: ");
        A.hienThi();
        System.out.print(" ");
        B.hienThi();
        System.out.print(" ");
        C.hienThi();
        System.out.print(" ");
        D.hienThi();
        System.out.println();
    }
}
