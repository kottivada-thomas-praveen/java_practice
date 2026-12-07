package OOPs.Abstraction;

public class rectangle extends shapes {

    int len;
    int bredth;

    rectangle(int len, int bredth){
        this.len = len;
        this.bredth = bredth;
    }
    
    @Override
    double area() {
        int area = len*bredth;
        return area;
    }

    public static void main(String[] args) {
        shapes r = new rectangle(7,9);
        
        System.out.println(r.area());
    }
}
