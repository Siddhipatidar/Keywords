package FinalKeyword;

public class FinalPractice {
    boolean flag=true;
    final int x;
    public FinalPractice(){
         x=20;
    }
    public FinalPractice(int flag){
        x=30;
    }
    void test(final int y) {
     //   y = 20; // Compilation error
    }
    public static void main(String[] args) {
        FinalPractice obj = new FinalPractice(4);
        System.out.println(obj.x);


    }
}
