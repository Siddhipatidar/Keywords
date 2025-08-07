package SuperKeyword;

public class Practice {
    void show(){
        System.out.println("Parent show");
    }
}
class Practice2 extends Practice{
    void show(){
       super.show();
        System.out.println("Child show");
    }
    public static void main(String[] args) {
        Practice2 c=new Practice2();
        c.show();
    }
}
