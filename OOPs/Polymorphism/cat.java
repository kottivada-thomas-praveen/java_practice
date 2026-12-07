package OOPs.Polymorphism;

public class cat extends animal {
    @Override
    void sound() {
        super.sound();
        System.out.println("cat meows");
    }

    public static void main(String[] args) {
        cat c = new cat();
        c.sound();
    }
}