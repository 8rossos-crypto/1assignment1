public class Course {
    private String courseName;
    private String instructor;
    private Student[] students;
//constructor
    public Course(String courseName, String instructor, int size) {
        this.courseName = courseName;
        this.instructor = instructor;
        this.students = new Student[size];
    }
//добавляем студента вэтот курс
    public void addStudent(Student s, int index) {
        if (index >= 0 && index < students.length && s != null) { //индекс типа не отрицательный,ине выходит за границы массива
            students[index] = s; //помещаем стцдента в массив
        } else {
            System.out.println("Invalid index or student");
        }
    }

    public double courseAverageGPA() {
        double sum = 0.0;
        int count = 0;

        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                sum += students[i].getGpa();
                count++; }
        }
        if (count == 0) {
            return 0.0;
        }
        return sum/count;
    }

    public Student highestCreditStudent(){
        Student max=null;
        for(int i=1; i<students.length;i++){
            if(students[i]!=null){
                if(max==null || students[i].getCredits()> max.getCredits()){ //max==null если в ячейке нет стцдента
                    max=students[i];
                }
            }
    }
        return max;
}

    @Override
    public String toString() {
        return "Course: " + courseName +
                ", Instructor: " + instructor +
                ", Average GPA: " + courseAverageGPA();
    }
}