package OOPs.Abstraction;

public class dog extends animal {
    void sound(){
        System.out.println("dog shouting.");
    }

    public static void main(String[] args) {
        dog d = new dog();
        d.eat();
        d.sound();
    }
}
