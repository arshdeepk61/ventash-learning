package staticKeyword;

class student {
    static String college = "ABC College";
    String name;

    student(String name) {
        this.name = name;
    }

    public static void main(String[] args) {
        student s1 = new student("Arsh");
        student s2 = new student("John");

        System.out.println(s1.college);
        System.out.println(s2.college);
    }
}
