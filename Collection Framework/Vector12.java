/*Q12.Create an Employee POJO class with:
● id
● name
● salary
Store employees in Vector and display employees having salary greater than 25000.
Description
Logical operation:
if(salary > 25000)
Input
1 Raj 20000
2 Simran 30000
3 Ajay 27000
4 Ramesh 18000
Output
Employees with salary above 25000:
2 Simran 30000
3 Ajay 27000
*/
import java.util.*;
class Employee {
    private int id;
    private String name;
    private double salary;

    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }
    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public double getSalary() {
        return salary;
    }
}

public class Vector12 {
    public static void main(String[] args) {
        Vector<Employee> v = new Vector<>();
        v.add(new Employee(1, "Raj", 20000));
        v.add(new Employee(2, "Simran", 30000));
        v.add(new Employee(3, "Ajay", 27000));
        v.add(new Employee(4, "Ramesh", 18000));

        System.out.println("Employees with salary above 25000:");
        for (Employee e : v) {
            if (e.getSalary() > 25000) {
               System.out.println(
                  e.getId() + " " +
                  e.getName() + " " +
                  e.getSalary()
                );
            }
        }
    }
}
