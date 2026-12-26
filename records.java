public record records(String name, int age, String branch) {
    public static void main(String[] args) {
        records records = new records("Thomas", 20, "cse");
        records records2 = new records("Praveen", 25, "ece");
        records records3 = new records("peter", 29, "eee");

        System.out.println(records);
        System.out.println(records2);
        System.out.println(records3 + "\n");

        System.out.println(records.name());
        System.out.println(records2.name());
        System.out.println(records3.name());
    }

}
