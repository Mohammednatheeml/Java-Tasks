package collectiontask1;


import java.util.*;



public class StudentExamination {

    public static void main(String[] args) {

        // 1. ArrayList - Store student names
        ArrayList<String> studentNames = new ArrayList<>();

        studentNames.add("Arun");
        studentNames.add("Kumar");
        studentNames.add("Priya");
        studentNames.add("Rahul");
        studentNames.add("David");

        System.out.println("===== ARRAYLIST =====");
        for (String name : studentNames) {
            System.out.println(name);
        }


        // Create student objects
        Student s1 = new Student(101, "Arun", 85, "arun@gmail.com");
        Student s2 = new Student(102, "Kumar", 95, "kumar@gmail.com");
        Student s3 = new Student(103, "Priya", 90, "priya@gmail.com");
        Student s4 = new Student(104, "Rahul", 75, "rahul@gmail.com");
        Student s5 = new Student(105, "David", 80, "david@gmail.com");


        // 2. Deque - Students waiting for registration
        Deque<String> registrationQueue = new ArrayDeque<>();

        registrationQueue.addFirst("Arun");
        registrationQueue.addLast("Kumar");
        registrationQueue.addLast("Priya");
        registrationQueue.addLast("Rahul");

        System.out.println("\n===== DEQUE =====");
        System.out.println("First Student: " + registrationQueue.peekFirst());
        System.out.println("Last Student: " + registrationQueue.peekLast());

        registrationQueue.removeFirst();

        System.out.println("After Registration:");
        for (String name : registrationQueue) {
            System.out.println(name);
        }


        // 3. HashMap - Store student ID and marks
        HashMap<Integer, Integer> studentMarks = new HashMap<>();

        studentMarks.put(101, 85);
        studentMarks.put(102, 95);
        studentMarks.put(103, 90);
        studentMarks.put(104, 75);
        studentMarks.put(105, 80);

        System.out.println("\n===== HASHMAP =====");
        for (Map.Entry<Integer, Integer> entry : studentMarks.entrySet()) {
            System.out.println("Student ID: " + entry.getKey()
                    + " Marks: " + entry.getValue());
        }


        // 4. PriorityQueue - Highest marks first
        PriorityQueue<Student> ranking = new PriorityQueue<>(
                (a, b) -> Integer.compare(b.marks, a.marks)
        );

        ranking.add(s1);
        ranking.add(s2);
        ranking.add(s3);
        ranking.add(s4);
        ranking.add(s5);

        System.out.println("\n===== PRIORITY QUEUE =====");
        int rank = 1;

        while (!ranking.isEmpty()) {
            Student s = ranking.poll();

            System.out.println("Rank " + rank +
                    " - " + s.name +
                    " - Marks: " + s.marks);

            rank++;
        }


        // 5. HashSet - Store unique email IDs
        HashSet<String> emails = new HashSet<>();

        emails.add(s1.email);
        emails.add(s2.email);
        emails.add(s3.email);
        emails.add(s4.email);
        emails.add(s5.email);

        emails.add("arun@gmail.com"); // Duplicate email

        System.out.println("\n===== HASHSET =====");
        for (String email : emails) {
            System.out.println(email);
        }

        System.out.println("Unique Emails: " + emails.size());


        // 6. Stack - Recently entered student records
        Stack<Student> studentRecords = new Stack<>();

        studentRecords.push(s1);
        studentRecords.push(s2);
        studentRecords.push(s3);
        studentRecords.push(s4);
        studentRecords.push(s5);

        System.out.println("\n===== STACK =====");

        System.out.println("Recently Entered Student:");
        System.out.println(studentRecords.peek());

        System.out.println("\nRemoving Latest Record:");
        System.out.println(studentRecords.pop());


        // 7. TreeSet - Sorted roll numbers
        TreeSet<Integer> rollNumbers = new TreeSet<>();

        rollNumbers.add(105);
        rollNumbers.add(102);
        rollNumbers.add(104);
        rollNumbers.add(101);
        rollNumbers.add(103);

        System.out.println("\n===== TREESET =====");
        System.out.println("Sorted Roll Numbers: " + rollNumbers);


        // 8. TreeMap - Student details sorted by roll number
        TreeMap<Integer, Student> sortedStudents = new TreeMap<>();

        sortedStudents.put(s1.rollNo, s1);
        sortedStudents.put(s2.rollNo, s2);
        sortedStudents.put(s3.rollNo, s3);
        sortedStudents.put(s4.rollNo, s4);
        sortedStudents.put(s5.rollNo, s5);

        System.out.println("\n===== TREEMAP =====");

        for (Map.Entry<Integer, Student> entry : sortedStudents.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}

