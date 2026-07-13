class Animal {
    void sound(){
        System.out.println("sound");
    }
}
class Dog extends Animal{
     void sound(){
         System.out.println("bark");
     }

}
public class oops {
    public static void main(String[] args) {
        Animal a = new Animal();
        Dog d = new Dog();
        a.sound();
        d.sound();
    }
}