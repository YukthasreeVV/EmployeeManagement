
public class ContractEmployee extends Employee {

    private double contractAmount;

    public ContractEmployee(int employeeId, String name, double contractAmount) {
        super(employeeId, name);
        this.contractAmount = contractAmount;
    }

    @Override
    public double calculateSalary() {
        return contractAmount;
    }
}
