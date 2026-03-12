import java.util.*;

/*
 Student Peer-to-Peer Skill Exchange and Collaboration
 Implemented using Data Structures in Java

 CO1 -> Searching & Sorting Algorithms
 CO2 -> Linked List ADT
 CO3 -> Queue (Chat message workflow)
 CO4 -> HashMap (Fast user lookup)
*/

class Student {

    int id;
    String name;
    List<String> skills;

    Student next;   // CO2: Linked List node reference

    public Student(int id, String name) {
        this.id = id;
        this.name = name;
        this.skills = new ArrayList<>();
        this.next = null;
    }

}

class SkillExchangeSystem {

    Student head = null;

    // CO4: HashMap used for fast lookup of students by ID
    HashMap<Integer, Student> studentMap = new HashMap<>();

    // CO3: Queue used for chat message workflow
    Queue<String> chatQueue = new LinkedList<>();


    // Add student
    public void addStudent(int id, String name) {

        Student newStudent = new Student(id, name);

        if (head == null) {
            head = newStudent;
        } else {

            Student temp = head;

            while (temp.next != null) {
                temp = temp.next;
            }

            temp.next = newStudent;
        }

        studentMap.put(id, newStudent);  // CO4 Hash table insert
        System.out.println("Student Added");
    }


    // Add skill
    public void addSkill(int id, String skill) {

        Student s = studentMap.get(id); // CO4 Fast lookup

        if (s != null) {
            s.skills.add(skill);
            System.out.println("Skill added");
        } else {
            System.out.println("Student not found");
        }
    }


    // CO1 Linear Search
    public void searchSkill(String skill) {

        Student temp = head;
        boolean found = false;

        while (temp != null) {

            if (temp.skills.contains(skill)) {
                System.out.println(temp.name + " knows " + skill);
                found = true;
            }

            temp = temp.next;
        }

        if (!found)
            System.out.println("No student found with that skill");
    }


    // CO1 Sorting (Bubble Sort)
    public void sortStudents() {

        List<Student> list = new ArrayList<>();

        Student temp = head;

        while (temp != null) {
            list.add(temp);
            temp = temp.next;
        }

        // Bubble Sort
        for (int i = 0; i < list.size(); i++) {
            for (int j = 0; j < list.size() - 1; j++) {

                if (list.get(j).name.compareTo(list.get(j + 1).name) > 0) {

                    Student t = list.get(j);
                    list.set(j, list.get(j + 1));
                    list.set(j + 1, t);
                }
            }
        }

        System.out.println("Students Sorted by Name");

        for (Student s : list) {
            System.out.println(s.name);
        }
    }


    // CO3 Queue chat simulation
    public void sendMessage(String msg) {

        chatQueue.add(msg);
        System.out.println("Message Sent");
    }

    public void receiveMessage() {

        if (chatQueue.isEmpty()) {
            System.out.println("No messages");
        } else {
            System.out.println("Received: " + chatQueue.poll());
        }
    }


    // Display students
    public void displayStudents() {

        Student temp = head;

        while (temp != null) {

            System.out.println("ID: " + temp.id);
            System.out.println("Name: " + temp.name);
            System.out.println("Skills: " + temp.skills);
            System.out.println("----------------");

            temp = temp.next;
        }
    }

}


public class Main {

    public static void main(String[] args) {

        SkillExchangeSystem system = new SkillExchangeSystem();
        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n1 Add Student");
            System.out.println("2 Add Skill");
            System.out.println("3 Search Skill");
            System.out.println("4 Sort Students");
            System.out.println("5 Send Message");
            System.out.println("6 Receive Message");
            System.out.println("7 Display Students");
            System.out.println("8 Exit");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    system.addStudent(id, name);
                    break;

                case 2:
                    System.out.print("Enter ID: ");
                    int sid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Skill: ");
                    String skill = sc.nextLine();

                    system.addSkill(sid, skill);
                    break;

                case 3:
                    sc.nextLine();
                    System.out.print("Enter Skill to Search: ");
                    String s = sc.nextLine();

                    system.searchSkill(s);
                    break;

                case 4:
                    system.sortStudents();
                    break;

                case 5:
                    sc.nextLine();
                    System.out.print("Enter Message: ");
                    String msg = sc.nextLine();

                    system.sendMessage(msg);
                    break;

                case 6:
                    system.receiveMessage();
                    break;

                case 7:
                    system.displayStudents();
                    break;

                case 8:
                    System.exit(0);

            }

        }

    }

}
