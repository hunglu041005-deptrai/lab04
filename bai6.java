public class bai6 {
    private double width;
    private double height;

    public bai6() {
        width = height = 1;
    }

    public bai6(double side) {
        width = height = side;
    }

    public bai6(double w, double h) {
        width = w;
        height = h;
    }

    public double getArea() {
        return width * height;
    }
}
