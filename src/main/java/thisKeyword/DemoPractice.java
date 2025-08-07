package thisKeyword;

public class DemoPractice {

  
    void show() {
        System.out.println("Hello show()");
        this.display();
    }

    int display() {
        System.out.println("Hello display()");
        return this.x;
    }

    int x=8;
    DemoPractice(int x){
        x=x;              //4 -> // Assigns parameter to itself, not the instance variable
        System.out.println(x);
    }


    public static void main(String[] args) {

        //new DemoPractice().show();
        DemoPractice d =new DemoPractice(4);
        System.out.println(d.display());
    }
}
