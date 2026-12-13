public class Main {
    public static void main(String[] args) {

        Student s1 = new Student("Alikhan", "250001", "CS");
        Student s2 = new Student("Amir", "250002", "CS");
        Student s3 = new Student("Samat", "250003", "BDA");
        Student s4 = new Student("Alua", "250004", "BDA");
        Student s5 = new Student("Banu", "250005", "BDA");

        s1.updateGPA(3.8);
        s1.addCredits(30);

        s2.updateGPA(3.2);
        s2.addCredits(20);

        s3.updateGPA(3.4);
        s3.addCredits(35);

        s4.updateGPA(3.3);
        s4.addCredits(25);

        s5.updateGPA(2.9);
        s5.addCredits(30);

        Student[] arr = {s1, s2, s3, s4, s5};

        System.out.println("STUDENTS:");
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }


        Course c1 = new Course("Linear Algebra", "Miss Aiya", 5);
        for (int i = 0; i < arr.length; i++) {
            c1.addStudent(arr[i], i);
        }
        System.out.println("COURSE INFORMATIon:");
        System.out.println(c1);
        System.out.println("highest credit student:" + c1.highestCreditStudent());


        System.out.println("STUDENT STATISTICS");
        System.out.println("Top student: " + getTopStudent(arr));
        System.out.println("Honors students:" + countHonors(arr));
        System.out.println("Total credits: " + totalCredits(arr));
    }

    //poisk luchego studenta
    public static Student getTopStudent(Student[] arr) {
        Student max = null;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null) {
                if (max == null) {
                    max = arr[i];
                } else if (arr[i].getGpa() > max.getGpa()) {
                    max = arr[i];
                }
            }
        }
        return max;
    }

    //poisk kolichestvo otlichnikov
    public static int countHonors(Student[] arr) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].isHonors()) {
                count++;
            }
        }
        return count;
    }

    //
    public static int totalCredits(Student[] arr) {
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null) {
                sum += arr[i].getCredits();
            }
        }
        return sum;

    }
}