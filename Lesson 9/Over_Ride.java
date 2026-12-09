class Parent{
    public void sayHello(){
    System.out.println("Hello from Parent");
    }
    
}
class Child extends Parent{
    @Override
     public void sayHello(){
    System.out.println("Hello from Child");
     }
}

public class Over_Ride{
    public static void main(String[] args){
        Parent p = new Child();
        Parent p1 = new Parent();
        p.sayHello();
        p1.sayHello();
    }
}