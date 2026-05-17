package staticKeyword;

public class staticInnerClass {
    static class Inner {
        void show() {
            System.out.println("Static inner class");
        }
    }
    public static void main(String[] args) {
        Inner inner = new Inner();
        inner.show();
    }
}
