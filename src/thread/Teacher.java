package thread;

public class Teacher extends Thread {

    ExamResult result;

    Teacher(ExamResult result) {
        this.result = result;
    }

    public void run() {

        try {
            Thread.sleep(2000);
        }
        catch (InterruptedException e) {
            System.out.println(e);
        }

        result.publishResult();
    }
}
