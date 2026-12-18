
public class Main {

    public static void main(String[] args) {

        Employee[] employees = {
            new FulltimeEmployee(101, "Ananya", 50000),
            new ParttimeEmployee(102, "Rahul", 80, 200),
            new ContractEmployee(103, "Priya", 30000)
        };

        System.out.println("EMPLOYEE SALARY DETAILS");
        System.out.println("-----------------------");

        for (Employee employee : employees) {

            employee.displayDetails();

            System.out.printf("Salary: %.2f%n", employee.calculateSalary());

            System.out.println("-----------------------");
        }
    }
}
