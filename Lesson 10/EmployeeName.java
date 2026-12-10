
import java.util.Scanner;

class Employee {

private String name;

public String getName() {

return name;

}

public void setName(String name) {

this.name = name;

}

}
public class EmployeeName{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Employee Name:");
        String name =sc.next();
        Employee e = new Employee();
        e.setName(name);
        System.out.println("Employee Name " + e.getName());
    }
}