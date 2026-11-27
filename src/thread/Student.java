package thread;

public class Student extends Thread {

    ExamResult result;

    Student(ExamResult result, String name) {

        this.result = result;
        this.setName(name);
    }

    public void run() {

        result.getResult(Thread.currentThread().getName());
    }
}
