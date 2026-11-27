package thread;

public class ExamResult {

    boolean resultPublished = false;

    synchronized void getResult(String studentName) {

        System.out.println(studentName + " is waiting for results...");

        try {

            while (!resultPublished) {
                wait();
            }

        }
        catch (InterruptedException e) {
            System.out.println(e);
        }

        System.out.println(studentName + " received the result!");
    }

    synchronized void publishResult() {

        System.out.println("Teacher is publishing the exam results...");

        resultPublished = true;

        System.out.println("Exam results published!");

        notifyAll();
    }
}
