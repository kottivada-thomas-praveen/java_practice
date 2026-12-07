package nestedClasses;

public class localClasses {
    void add(){
        System.out.println("add method");

        class InnerlocalClasses {
        
            int localmethod(){
                return 2+2;
            }
        }

        InnerlocalClasses i = new InnerlocalClasses();
        int m = i.localmethod();
        System.out.println(m);
    }

    public static void main(String[] args) {
        localClasses l = new localClasses();
        l.add();
    }
}
