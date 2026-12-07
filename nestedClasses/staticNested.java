package nestedClasses;

public class staticNested {
    static class InnerstaticNested {
    
        void display(){
            System.out.println("innerStatic Method called");
        }
    }

    public static void main(String[] args) {
        InnerstaticNested n = new InnerstaticNested();
        n.display();
    }
}
