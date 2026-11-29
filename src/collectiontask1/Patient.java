package collectiontask1;

public class Patient {
    int patientId;
    String name;
    int age;
    String disease;
    String contact;
    int priority;

    Patient(int patientId, String name, int age,
            String disease, String contact, int priority) {

        this.patientId = patientId;
        this.name = name;
        this.age = age;
        this.disease = disease;
        this.contact = contact;
        this.priority = priority;
    }

    public String toString() {
        return "ID: " + patientId +
               ", Name: " + name +
               ", Age: " + age +
               ", Disease: " + disease +
               ", Contact: " + contact +
               ", Priority: " + priority;
    }
}

