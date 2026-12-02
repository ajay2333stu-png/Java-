 class Counter {
    int number=10;
    void display(){
        System.out.println("The Number is" + number);
    }
    void increment(){
        number=number+1;
        System.out.println("The Number after increment is " + number);

    }
    public static void main(String[] args) {
        Counter obj1=new Counter();
        obj1.display();
        obj1.increment();

    }
}