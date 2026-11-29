package collectiontask1;


import java.util.*;


public class HospitalManagement {

    public static void main(String[] args) {

        // 1. ArrayList - Store all patients
        ArrayList<Patient> patients = new ArrayList<>();

        Patient p1 = new Patient(101, "Arun", 25,
                "Fever", "9876543210", 3);

        Patient p2 = new Patient(102, "Kumar", 45,
                "Heart Problem", "9876543211", 1);

        Patient p3 = new Patient(103, "Priya", 30,
                "Headache", "9876543212", 2);

        Patient p4 = new Patient(104, "Rahul", 50,
                "Accident", "9876543213", 1);

        patients.add(p1);
        patients.add(p2);
        patients.add(p3);
        patients.add(p4);

        System.out.println("===== ARRAYLIST =====");
        for (Patient p : patients) {
            System.out.println(p);
        }


        // 2. Deque - Waiting patients
        Deque<Patient> waitingList = new ArrayDeque<>();

        waitingList.addFirst(p1);
        waitingList.addLast(p2);
        waitingList.addLast(p3);

        System.out.println("\n===== DEQUE =====");
        System.out.println("First Patient: " + waitingList.peekFirst().name);
        System.out.println("Last Patient: " + waitingList.peekLast().name);

        waitingList.removeFirst();

        System.out.println("After removing first patient:");
        for (Patient p : waitingList) {
            System.out.println(p.name);
        }


        // 3. HashMap - Patient ID and details
        HashMap<Integer, Patient> patientMap = new HashMap<>();

        for (Patient p : patients) {
            patientMap.put(p.patientId, p);
        }

        System.out.println("\n===== HASHMAP =====");
        for (Map.Entry<Integer, Patient> entry : patientMap.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }


        // 4. PriorityQueue - Emergency patients
        PriorityQueue<Patient> emergencyQueue =
                new PriorityQueue<>(
                    Comparator.comparingInt(p -> p.priority)
                );

        emergencyQueue.add(p1);
        emergencyQueue.add(p2);
        emergencyQueue.add(p3);
        emergencyQueue.add(p4);

        System.out.println("\n===== PRIORITY QUEUE =====");
        while (!emergencyQueue.isEmpty()) {
            Patient p = emergencyQueue.poll();
            System.out.println(p.name + " - Priority: " + p.priority);
        }


        // 5. HashSet - Unique contact numbers
        HashSet<String> contacts = new HashSet<>();

        for (Patient p : patients) {
            contacts.add(p.contact);
        }

        contacts.add("9876543210"); // Duplicate contact

        System.out.println("\n===== HASHSET =====");
        for (String contact : contacts) {
            System.out.println(contact);
        }

        System.out.println("Unique contacts: " + contacts.size());


        // 6. Stack - Recently visited patients
        Stack<Patient> visitedPatients = new Stack<>();

        visitedPatients.push(p1);
        visitedPatients.push(p2);
        visitedPatients.push(p3);

        System.out.println("\n===== STACK =====");
        System.out.println("Recently visited patient: "
                + visitedPatients.peek().name);

        System.out.println("Removing latest visited patient: "
                + visitedPatients.pop().name);


        // 7. TreeSet - Sorted patient IDs
        TreeSet<Integer> sortedIds = new TreeSet<>();

        for (Patient p : patients) {
            sortedIds.add(p.patientId);
        }

        System.out.println("\n===== TREESET =====");
        System.out.println("Sorted Patient IDs: " + sortedIds);


        // 8. TreeMap - Patients sorted by patient ID
        TreeMap<Integer, Patient> sortedPatients = new TreeMap<>();

        for (Patient p : patients) {
            sortedPatients.put(p.patientId, p);
        }

        System.out.println("\n===== TREEMAP =====");
        for (Map.Entry<Integer, Patient> entry : sortedPatients.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}
