import java.util.ArrayList;
import java.util.Scanner;

public class StudentsClass {
    private static ArrayList<Student> students = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String [] args) {

        boolean isRunning = true;

        System.out.println("\nWelcome to Student Management System");
        while(isRunning) {
            System.out.println("\n1. View Students List");
            System.out.println("2. Add New Student");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");

            System.out.print("\nEnter your number choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    viewLists();
                    break;
                case 2:
                    addStudents();
                    break;
                case 3:
                    updateStudent();
                    break;
                case 4:
                    deleteStudent();
                    break;
                case 5:
                    isRunning = false;
                    sc.close();
                    break;

            }



        }
    }
    private static void viewLists() {

        System.out.println("\nStudents Lists");


        if(students.isEmpty()) {
            System.out.println("No List of Students at the moment");
        }
        for(Student  s: students) {
            System.out.println(s);
        }


    }
    private static void addStudents() {
        System.out.println("\nAdd Student Section");


        System.out.print("\nEnter Student's name: ");
        String name = sc.nextLine();


        System.out.print("Enter Student's age: ");
        int age = sc.nextInt();


        System.out.print("Enter Student's Gender: ");
        String gender = sc.nextLine();


        System.out.println("Enter Student's ID: ");
        int studentID = sc.nextInt();


        students.add(new Student(name, age, gender, studentID));
        System.out.println("Student Added Successfully!");
    }
    private static void updateStudent() {

        boolean isFound = false;

        System.out.println("\nUpdate Student Section");

        System.out.print("\nEnter Student ID: ");
        int choice = sc.nextInt();
        sc.nextLine();


        for (Student s : students) {
            if (choice == s.getStudentID()) {
                isFound = true;

                System.out.print("Enter Student's name: ");
                String newName = sc.nextLine();

                System.out.print("Age: ");
                int newAge = sc.nextInt();
                sc.nextLine();

                System.out.print("Gender: ");
                String newGender = sc.nextLine();

                System.out.print("New Student ID: ");
                int newID = sc.nextInt();

                s.newName(newName);
                s.newAge(newAge);
                s.newGender(newGender);
                s.newStudentID(newID);
                System.out.println("Student updated successfully!");
            }

        }
        if (!isFound) {
            System.out.println("Student ID not found");

        }
    }
    private static void deleteStudent() {
        System.out.println("\nDelete Student Section");

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();

        boolean isFound = students.removeIf(s -> id == s.getStudentID());
        System.out.println(id + " is deleted successfully!");

        if(!isFound) {
            System.out.println("Student ID:" + id + " is not found in the system.");
        }
    }
}


























