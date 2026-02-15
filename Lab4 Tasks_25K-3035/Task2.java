package Lab4;

class Employee {

    int id;
    String name;
    double salary;

    Employee(int i, String n, double s) {
        id = i;
        name = n;
        salary = s;
    }

    //Copy constructor
    Employee(Employee e) {
        id = e.id;
        name = e.name;
        salary = e.salary;
    }

    // Method to display details
    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
        System.out.println("----------------------");
    }
}

public class Task2 {
    public static void main(String[] args) {
        // Original object
        Employee emp1 = new Employee(101, "Ali", 50000);
        // Duplicate object using copy constructor
        Employee emp2 = new Employee(emp1);

        // Change duplicate's data
        emp2.name = "Ahmed";
        emp2.salary = 60000;
        System.out.println("Original Employee:");
        emp1.display();
        System.out.println("Duplicate Employee:");
        emp2.display();
    }
}

