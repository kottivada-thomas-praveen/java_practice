package OOPs.Polymorphism;

// Method Overloading
public class calculator {
    void add(int a,int b){
        System.out.printf("Addition of two integers : "+a+b);
    }

    void add(int x, int y, int z){
        System.out.printf("Addition of 3 integers : "+x+y+z);
    }

    double add(double a, double b){
        return a+b;
    }

    public static void main(String[] args) {
        calculator c = new calculator();
        c.add(3, 4);
        System.out.println();
        c.add(9, 5, 10);
        System.out.println();
        System.out.println("Addition of double values : "+c.add(1.07, 2.07));
    }
}
