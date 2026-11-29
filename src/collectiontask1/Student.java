package collectiontask1;

public class Student {
    int rollNo;
    String name;
    int marks;
    String email;

    Student(int rollNo, String name, int marks, String email) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
        this.email = email;
    }

    public String toString() {
        return "Roll No: " + rollNo +
               ", Name: " + name +
               ", Marks: " + marks +
               ", Email: " + email;
    }
}
