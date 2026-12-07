package OOPs.encapsulation;

public class student {
    private String name;
    private int age;

    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name = name;
    }

    public int getAge(){
        return age;
    }

    public void setAge(int age){
        this.age = age;
    }

    public static void main(String[] args) {
        student s = new student();
        s.setName("Thomas");
        System.out.println("Name : " + s.getName());
        s.setAge(20);
        System.out.println("Age : "+ s.getAge());
    }


}
