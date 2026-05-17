package org.example.org;

public class modifer extends Modifier {

    void test() {
        System.out.println(x); // ok
        System.out.println(z); // ok
   //     System.out.println(w); // ok (same package)
        // System.out.println(y); // ERROR: private
    }
    public static void main(String[] args) {

        new modifer().test();
    }
}
