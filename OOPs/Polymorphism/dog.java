package OOPs.Polymorphism;

public class dog extends animal {
    @Override
    void sound() {
        super.sound();
        System.err.println("dog barks");
    }

    public static void main(String[] args) {
        dog d = new dog();
        d.sound();
    }
}
