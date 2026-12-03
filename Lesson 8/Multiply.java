class Mammals {
    void mam(){
        System.out.println("Inside Mammals class");
    }
}
class Lion extends Mammals{
    void roar(){
        System.out.println("Inside Lion class");
    }
}

class Human extends Mammals{
    void hum(){
        System.out.println("Inside Human");
    }

}
class Multiply {
    public static void main(String[] args) {
        Lion ob = new Lion();
        //ob.mam();
        Human ob1 = new Human();
        ob.roar();
       // ob.mam();
        ob1.hum();
    }
}