package OOPs.Polymorphism;

public class cow extends animal{
    @Override
    void sound() {
        super.sound();
        System.err.println("cow moos");
    }

    public static void main(String[] args) {
        cow c = new cow();
        c.sound();
    }
}
