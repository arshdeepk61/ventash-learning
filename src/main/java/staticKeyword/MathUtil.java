package staticKeyword;

class MathUtil {
    static int add(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {
        int result = MathUtil.add(10, 20);
        System.out.println(result);
    }
}