 class Employee 
 {
    int empno;
    String name;
    float sal;

    Employee(){
        empno = 101;
        name = "Ajay Padmanaban";
        sal = 10000f;
    }
    void Disply(){
        System.out.println(empno + " | " + name + " | " + sal);
    }
}



class Main
{
    public static void main(String[] args) {
        
        Employee emp1 = new Employee();


        emp1.Disply();

    }
}

