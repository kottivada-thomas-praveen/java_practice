package OOPs.Abstraction;

public class circle extends shapes {
    static double pi = 3.14;
    int radius1;
    int radius2;

    circle(int radius1, int radius2){
        this.radius1 = radius1;
        this.radius2 = radius2;
    }

    @Override
    double area() {
        // TODO Auto-generated method stub
        return pi*radius1*radius2;
    }

    public static void main(String[] args) {
        shapes c = new circle(4,6);
        System.out.println(c.area());

    }

}
