package OOPs.Polymorphism;

public class display {
    void show(int number){
        System.err.println(number);
    }

    void show(String name){
        System.out.println(name);
    }

    void show(double number){
        System.out.println(number);
    }

    void show(int number1, String name2){
        System.out.println("name : "+name2 +'\n' + "number : " + number1);
    }

    public static void main(String[] args) {
        display d = new display();
        d.show(7);
        d.show(7.7);
        d.show("Thomas");
        d.show(7, "Thomas");
    }
}
