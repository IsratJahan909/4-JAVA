public class Employee {
    public Long id;
    public String name;
    public String designation;
    public double salary;

    public Employee() {
    }

    public Employee(Long id, String name, String designation, double salary) {
        this.name = name;
        this.designation = designation;
        this.salary = salary;
        this.id = id;
    }

  public Employee( String name, String designation, double salary) {
        this.name = name;
        this.designation = designation;
        this.salary = salary;
    }
    public double getSalary() {
        if (designation == "MD") {
            return salary * 1.5;
        } else if (designation == "DEV") {
            return salary * 1.2;
        } else if (designation == "MAN") {
            return salary * 1.1;
        } else if (designation == "DES") {
            return salary * 1.3;
        } else if (designation == "HR") {
            return salary * 1.4;
        } else {
            return salary;
        }
    }

    public static double calculateTax(double salary, double prtcent) {
        return salary * prtcent / 100;
    }
    
    public static double calculateTax(double annualSalary) {
        double tax = 0;
        double remaining = annualSalary;

        // Slab 1: Up to BDT 350,000 → 0%
        double slab1 = 350000;
        if (remaining <= slab1) {
            return 0;
        }
        remaining -= slab1;

        // Slab 2: Next 100,000 → 5%
        double slab2 = 100000;
        if (remaining <= slab2) {
            return tax + (remaining * 0.05);
        }
        tax += slab2 * 0.05;
        remaining -= slab2;

        // Slab 3: Next 400,000 → 10%
        double slab3 = 400000;
        if (remaining <= slab3) {
            return tax + (remaining * 0.10);
        }
        tax += slab3 * 0.10;
        remaining -= slab3;

        // Slab 4: Next 500,000 → 15%
        double slab4 = 500000;
        if (remaining <= slab4) {
            return tax + (remaining * 0.15);
        }
        tax += slab4 * 0.15;
        remaining -= slab4;

        // Slab 5: Next 500,000 → 20%
        double slab5 = 500000;
        if (remaining <= slab5) {
            return tax + (remaining * 0.20);
        }
        tax += slab5 * 0.20;
        remaining -= slab5;

        // Slab 6: Next 2,000,000 → 25%
        double slab6 = 2000000;
        if (remaining <= slab6) {
            return tax + (remaining * 0.25);
        }
        tax += slab6 * 0.25;
        remaining -= slab6;

        // Remaining income → 30%
        tax += remaining * 0.30;
        return tax;
    }
}
