import nestedClasses.staticNested;

// public class Main {

    // {
    //     System.err.println("Non-static block");
    // }
    // static{
    //     System.err.println("Static block");
    // }
    // public static void main(String[] args) {
    //     for(int i=0;i<5;i++){
    //         System.out.println("hello world");
    //     }
    // }

    public class main {

    static {
        System.out.println("A");
    }

    {
        System.out.println("B");
    }

    main() {
        System.out.println("C");
    }

    public static void main(String[] args) {

        main obj1 = new main();
        main obj2 = new main();

    }
}

// }
