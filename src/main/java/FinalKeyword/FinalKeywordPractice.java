package FinalKeyword;

import java.util.ArrayList;
import java.util.List;

public class FinalKeywordPractice {
    public static void main(String[] args) {
        final int x=10;
       // x=20;                           not allowerd

        //  Final Reference Variable
        final List<String> names = new ArrayList<>();
        names.add("Alice");              //  allowed
       // names = new ArrayList<>();       not allowed

        class Animal {
            final void sound() {
                System.out.println("Animal makes a sound");
            }
        }

        class Dog extends Animal {
            //  Compilation error
//            void sound() {
//                System.out.println("Dog barks");
//            }
        }

    }
}
