package thisKeyword;

public class Person {
    String name;
    int age;
    Person setName(String name){
        this.name=name;
        return this;
    }
    Person setAge(int age) {
        this.age=age;
        return this;
    }
    void display() {
        System.out.println("Name: " + name + ", Age: " + age);
    }

    public static void main(String[] args) {
        new Person().setName("Siddhi").setAge(21).display();

    }
}
