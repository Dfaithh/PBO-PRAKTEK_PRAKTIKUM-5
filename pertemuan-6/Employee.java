public class Employee extends Sortable {
    private String name;
    protected double salary;   
    private int hireDay, hireMonth, hireYear;

    public Employee(String n, double s, int day, int month, int year) {
        name = n;
        salary = s;
        hireDay = day;
        hireMonth = month;
        hireYear = year;
    }

    public void print() {
        System.out.printf("%s %.2f %d%n", name, salary, hireYear());
    }

    public void raiseSalary(double byPercent) {
        salary *= 1 + byPercent / 100;
    }

    public int hireYear() {
        return hireYear;
    }

    @Override
    public int compare(Sortable b) {
        if (!(b instanceof Employee)) {
            throw new IllegalArgumentException("Can only compare Employee with Employee");
        }
        Employee eb = (Employee) b;
        return Double.compare(this.salary, eb.salary); // -1, 0, +1
    }

    @Override
    public String toString() {
        return String.format("%s (salary=%.2f, hireYear=%d)", name, salary, hireYear);
    }
}
