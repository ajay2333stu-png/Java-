class Animal {
    void eat(){
        System.out.println("Eating Animal!!!");
    }
}
class Lion extends Animal{
    void roar(){
        System.out.println("Roaring Animal");
    }
}
class BabyLion extends Lion {
    void weep(){
        System.out.println("Weeping Animal:(");
    }
}
class MultLevel{
    public static void main(String[] args) {
        BabyLion ob = new BabyLion();
        ob.weep();
        ob.roar();
        ob.eat();

    }
}