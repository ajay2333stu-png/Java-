class Parent
{
    int age,id;
    String name;
    void naming(String name)
    {
        System.out.println("Name:"+name);
    }
}


class Child extends Parent{
    void age(int age){
        System.out.println("Age of student is"+age);
    }
}

class Main
{
    public static void main(String [] er) {
        
        Child s = new Child();
        s.naming("Ajay");
        s.age(15);

    }
}