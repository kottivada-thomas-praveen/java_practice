package enums;

enum Student {
    THOMAS(101, "Thomas", 85.5),
    RAHUL(102, "Rahul", 90.5);

    int id;
    String name;
    double marks;

    Student(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    void display() {
        System.out.println(id + " " + name + " " + marks);
    }
}

public class Main{
    public static void main(String[] args) {

        Student.THOMAS.display();
        Student.RAHUL.display();
    }
}