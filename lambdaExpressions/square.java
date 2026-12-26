package lambdaExpressions;

@FunctionalInterface
interface square1 {
    public int square(int a);
}

/**
 * Innersquare
 */
public class square implements square1 {

    public static void main(String[] args) {
        square1 s1 = a -> a*a; 
        System.out.println(s1.square(7));
    }


    @Override
    public int square(int a) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'square'");
    }

    
}
