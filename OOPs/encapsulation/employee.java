package OOPs.encapsulation;

public class employee {
    private String name;
    private int salary;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public int getSalary() {
        return salary;
    }

    public static void main(String[] args) {
        employee e = new employee();
        e.setName("Thomas");
        System.out.println("Name : "+e.getName());
        e.setSalary(110000);
        System.out.println("Salary : "+e.getSalary());
    }
}
