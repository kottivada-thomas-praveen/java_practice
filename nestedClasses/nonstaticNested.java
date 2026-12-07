package nestedClasses;

public class nonstaticNested {
    /**
     * InnernonstaticNested
     */
    public class InnernonstaticNested {
    
        void display(){
            System.out.println("innerStatic Method called");
        }
    }

    public static void main(String[] args) {
        nonstaticNested n1 = new nonstaticNested();
        n1.new InnernonstaticNested().display();;

    }
}
