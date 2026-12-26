package lambdaExpressions;

public class add implements mainOperation {
    public int calculate(int a) {
        return 0;
    }


    public static void main(String[] args) {
        // mainOperation sub = new mainOperation() {
        //     @Override
        //     public void calculate(int a, int b) {
        //         System.out.println(a-b);
        //     }
        // };

        // mainOperation product = (int a, int b) -> {
        //     System.out.println(a*b);
        // };

        // mainOperation multiply = (int a, int b) -> {
        //     System.out.println(a*2 + b*2);
        // };

        // multiply.calculate(7, 2);

        // product.calculate(9, 9);
        // add a = new add();
        // a.calculate(7, 7);
        // sub.calculate(9, 3);

        mainOperation add = (a) -> a;
        System.out.println(add.calculate(100));
    }
}