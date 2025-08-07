package SuperKeyword;

public class Parent {
      int x=10;
      Parent(){
          System.out.println("Parent Class Construtor");
      }
      Parent(int x){
          this();
          System.out.println("Parameterized Constructor");
      }

}
class child extends Parent{
   int x=20;
    void display() {
        System.out.println(x);
        System.out.println(super.x);
    }
    child(){
        super(4);
        System.out.println("Child Class Constructor");
    }
    child(int x){
        super();
        System.out.println("Child Parameterized Constructor");
    }
    public static void main(String[] args) {
        child c = new child();
        child c1=new child(3);
        c.display();
    }
}
