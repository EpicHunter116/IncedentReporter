public class Technician extends User {
    private String department;

    public Technician(String name, String role, String department) {
        super(name, role);
        this.department = department;
    }

    @Override
    public void displayUserInfo() {
        System.out.printf("Technician: %s | Role: %s | Department: %s%n",
                name, role, department);
    }
}