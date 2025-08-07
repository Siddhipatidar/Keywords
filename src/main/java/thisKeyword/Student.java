package thisKeyword;

public class Student {

        int a;
        int b;

        Student() {
            this(10,20);
            System.out.println("Default Constructor");
        }
        Student(int a, int b) {
            // this();  compile time error ->recursive constructor call
            this.a = a;
            this.b = b;
            System.out.println("Parameterized Constructor");
        }

        void display() {
            this.show();
            System.out.println("a = " + a + " b = " + b);
        }
        void show()
        {
            System.out.println("Inside show function");
        }
        public static void main(String[] args) {
            Student std=new Student();
            std.display();
        }
}
