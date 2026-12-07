package nestedClasses;

public class anonymousClasses {
    public static void main(String[] args) {
        InneranonymousClasses i = new InneranonymousClasses(){
            void print() {
                System.out.println("updated print method is called");
            }
        };

        i.print();
    }
}

/**
 * InneranonymousClasses
 */
class InneranonymousClasses {
    void show(){
        System.err.println("show method is called");
    }

    void print(){
        System.err.println("print method is called");
    }
    
}
