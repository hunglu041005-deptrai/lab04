public class Main2 {
    public static void main(String[] args) {
        bai2 acc = new bai2("001", "Hung", 1000);
        acc.deposit(500);
        acc.displayInfo();
        acc.withdraw(300);
        acc.displayInfo();
    }
}
