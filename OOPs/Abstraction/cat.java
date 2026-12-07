package OOPs.Abstraction;

public class cat extends animal {
    void sound(){
        System.out.println("cat shouting");
    }

    public static void main(String[] args) {
        animal c = new cat();
        c.sound();
        c.eat();
    }
}
