package classesAndObjects;

public class simple {
    String name;
    int age;
    String company;
    float salary;

    simple(String name,
    int age,
    String company,
    float salary){
        this.name = name;
        this.age = age;
        this.company = company;
        this.salary = salary;
    }

    public int add(int a, int b){
        return a+b;
    }

    public int sub(int a, int b){
        return a-b;
    }

    public int multiply(int a, int b){
        return a*b;
    }

    public int div(int a, int b){
        return a/b;
    }

    @Override
    public String toString() {
        return "Name: " + name +
               ", Age: " + age +
               ", company: " + company +
               ", salary: " + salary;
    }


    public static void main(String[] args) {
        simple s = new simple("thomas", 20, "infotact solutions", 1000000);

        System.out.println(s.add(7, 9));
        System.out.println(s.sub(9, 6));
        System.out.println(s.multiply(7, 7));
        System.out.println(s.div(49, 1));

        System.out.println(s.toString());

    }
}
