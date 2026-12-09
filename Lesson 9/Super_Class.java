class superclass{
    int number = 67;
} 
class SubClass extends superclass{
//int number = 777;
void printNumber(){
    System.out.println("Number is ... "+ number);

}


}
class Super_Class {
    public static void main(String[] args) {
        SubClass sub = new SubClass();
        sub.printNumber();

    }
}
