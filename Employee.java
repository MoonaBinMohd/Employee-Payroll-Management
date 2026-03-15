public class Employee {

    int id;
    String name;
    double basicSalary;
    double bonus;
    double deductions;

    public Employee(int id, String name, double basicSalary, double bonus, double deductions) {
        this.id = id;
        this.name = name;
        this.basicSalary = basicSalary;
        this.bonus = bonus;
        this.deductions = deductions;
    }

    public double calculateNetSalary() {
        return basicSalary + bonus - deductions;
    }
}