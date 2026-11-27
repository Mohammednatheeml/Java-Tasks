package thread;



public class ExamMain {

    public static void main(String[] args) {

        ExamResult result = new ExamResult();

        Student s1 = new Student(result, "Student 1");
        Student s2 = new Student(result, "Student 2");
        Student s3 = new Student(result, "Student 3");

        Teacher teacher = new Teacher(result);

        s1.start();
        s2.start();
        s3.start();

        teacher.start();
    }
}

