package strings;

public class IsEmpty {
    public static void main(String[] args) {
        String s = "";

        if (s.isEmpty()) {
            System.err.println("Empty");
        } else {
            System.err.println("The String is"+s);
        }
    }
}