public class Main {
    public static void main(String[] args) {

        Student s1 = new Student("Alikhan", "250001", "CS");
        Student s2 = new Student("Amir", "250002", "CS");

        s1.updateGPA(3.8);
        s1.addCredits(30);

        s2.updateGPA(3.2);
        s2.addCredits(20);

        Course c1 = new Course("OOP Java", "Mr. Smith", 5);

        c1.addStudent(s1, 0);
        c1.addStudent(s2, 1);

        System.out.println(c1);
        System.out.println(c1.highestCreditStudent());
    }
}