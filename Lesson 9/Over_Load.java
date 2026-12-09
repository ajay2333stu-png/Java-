class Student 
{
    int id;
    String name;
    float stipend;

    Student(){}

    Student(int id, String name){
        this.id = id;
        this.name = name;
    }

    Student(int id, String name, float stipend){
        this.id = id;
        this.name = name;
        this.stipend=stipend;
     }
     void display(){
        System.out.println(this.id + " | " + this.name + " | " + this.stipend);
     }
    

}
public class Over_Load
{
public static void main(String[] args) {
    Student st1 = new Student();
    Student st2 = new Student(17,"Ajay");
    Student st3 = new Student(77,"Cody",100000);


    st1.display();
    st2.display();
    st3.display();

    }
}