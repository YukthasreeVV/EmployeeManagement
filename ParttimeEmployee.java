
public class ParttimeEmployee extends Employee {

    private int hoursWorked;
    private double hourlyRate;

    public ParttimeEmployee(int employeeId, String name, int hoursWorked, double hourlyRate) {
        super(employeeId, name);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double calculateSalary() {
        return hoursWorked * hourlyRate;
    }
}
