public class Main {

    public static void main(String[] args) {

        Student s1 = new Student(101, "Rahul", 85);
        Student s2 = new Student(102, "Aman", 90);

        StudentManagement sm = new StudentManagement();

        sm.display(s1);

        System.out.println();

        sm.display(s2);
    }
}