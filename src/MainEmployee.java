class Employee {
    String emp_name;
    int emp_id;
    double emp_salary;

    void display() {
        System.out.println("Employee Name: " + emp_name);
        System.out.println("Employee ID: " + emp_id);
        System.out.println("Employee Salary: " + emp_salary);
    }
}

class Department {
    int dep_id;
    String dep_name;

    void display() {
        System.out.println("Department ID: " + dep_id);
        System.out.println("Department Name: " + dep_name);
    }
}

public class MainEmployee {
    public static void main(String[] args) {
        Employee e = new Employee();
        e.emp_name = "Rahul";
        e.emp_id = 101;
        e.emp_salary = 45000;

        Department d = new Department();
        d.dep_id = 10;
        d.dep_name = "IT";

        e.display();
        d.display();
    }
}
