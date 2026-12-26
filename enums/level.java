package enums;

enum Level {
    LOW(1),
    MEDIUM(2),
    HIGH(3);

    int value;

    Level(int value) {
        this.value = value;
    }

    public static void main(String[] args) {
        // level l1 = new Level(1); not valid
        Level l = Level.HIGH; // valid
        System.out.println(l);
    }
}