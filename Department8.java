public class Department8 {
    private String deptName;
    private bai8Employee employee;

    public Department8(String deptName, bai8Employee employee) {
        this.deptName = deptName;
        this.employee = employee;
    }

    public void display() {
        System.out.print("Department: " + deptName + ", Employee: ");
        employee.display();
        System.out.println();
    }
}
