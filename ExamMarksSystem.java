import java.util.*;

public class ExamMarksSystem {

    static String[] studentNames;
    static String[] subjectNames;
    static int[][] marks;
    static int numStudents, numSubjects;
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.print("Enter number of students: ");
        numStudents = sc.nextInt();
        System.out.print("Enter number of subjects: ");
        numSubjects = sc.nextInt();
        sc.nextLine();

        studentNames = new String[numStudents];
        subjectNames = new String[numSubjects];
        marks = new int[numStudents][numSubjects];

        // Enter subject names
        System.out.println("\n--- Enter Subject Names ---");
        for (int j = 0; j < numSubjects; j++) {
            System.out.print("Enter subject " + (j + 1) + " name: ");
            subjectNames[j] = sc.nextLine();
        }

        // Enter student names and marks
        System.out.println("\n--- Enter Student Details ---");
        for (int i = 0; i < numStudents; i++) {
            System.out.print("\nEnter student " + (i + 1) + " name: ");
            studentNames[i] = sc.nextLine();
            for (int j = 0; j < numSubjects; j++) {
                System.out.print("  Enter marks for " + subjectNames[j] + ": ");
                marks[i][j] = sc.nextInt();
            }
            sc.nextLine();
        }

        // Menu
        int choice;
        do {
            System.out.println("\n========== MENU ==========");
            System.out.println("1. Display all data");
            System.out.println("2. Sort marks of a student");
            System.out.println("3. Search a mark");
            System.out.println("4. Marks above 90");
            System.out.println("5. Marks below 25");
            System.out.println("6. Exit");
            System.out.println("==========================");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1: displayAll(); break;
                case 2: sortMarks(); break;
                case 3: searchMark(); break;
                case 4: marksAbove90(); break;
                case 5: marksBelow25(); break;
                case 6: System.out.println("Exiting... Goodbye!"); break;
                default: System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 6);
    }

    // ===================== 1. Display All =====================
    static void displayAll() {
        System.out.println("\n========== ALL STUDENT DATA ==========");
        System.out.printf("%-20s", "Student");
        for (String sub : subjectNames)
            System.out.printf("%-15s", sub);
        System.out.println();
        System.out.println("-".repeat(20 + 15 * numSubjects));

        for (int i = 0; i < numStudents; i++) {
            System.out.printf("%-20s", studentNames[i]);
            for (int j = 0; j < numSubjects; j++)
                System.out.printf("%-15d", marks[i][j]);
            System.out.println();
        }
    }

    // ===================== 2. Sort Marks (Selection Sort) =====================
    static void sortMarks() {
        System.out.print("\nEnter student name to sort marks: ");
        String name = sc.nextLine();
        int idx = findStudent(name);
        if (idx == -1) {
            System.out.println("Student not found!");
            return;
        }

        // Copy marks for display
        int[] arr = marks[idx].clone();
        String[] subs = subjectNames.clone();

        // Selection Sort on marks (also track subject names accordingly)
        for (int i = 0; i < arr.length - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[minIdx])
                    minIdx = j;
            }
            // Swap marks
            int temp = arr[minIdx];
            arr[minIdx] = arr[i];
            arr[i] = temp;
            // Swap subject names accordingly
            String tmpSub = subs[minIdx];
            subs[minIdx] = subs[i];
            subs[i] = tmpSub;
        }

        System.out.println("\nSorted marks of " + studentNames[idx] + " (Ascending):");
        System.out.printf("%-15s %-10s%n", "Subject", "Marks");
        System.out.println("-".repeat(25));
        for (int i = 0; i < arr.length; i++)
            System.out.printf("%-15s %-10d%n", subs[i], arr[i]);
    }

    // ===================== 3. Search a Mark (Binary Search after sort) =====================
    static void searchMark() {
        System.out.print("\nEnter student name to search: ");
        String name = sc.nextLine();
        int idx = findStudent(name);
        if (idx == -1) {
            System.out.println("Student not found!");
            return;
        }

        System.out.print("Enter mark to search: ");
        int target = sc.nextInt();
        sc.nextLine();

        // Sort copy for binary search
        int[] arr = marks[idx].clone();
        selectionSort(arr);

        int result = binarySearch(arr, target);
        if (result != -1)
            System.out.println("Mark " + target + " FOUND at sorted position " + (result + 1) + " for student " + studentNames[idx]);
        else
            System.out.println("Mark " + target + " NOT FOUND for student " + studentNames[idx]);
    }

    // ===================== 4. Marks Above 90 =====================
    static void marksAbove90() {
        System.out.println("\n========== MARKS ABOVE 90 ==========");
        boolean found = false;
        for (int i = 0; i < numStudents; i++) {
            for (int j = 0; j < numSubjects; j++) {
                if (marks[i][j] > 90) {
                    System.out.println("Student: " + studentNames[i] +
                            " | Subject: " + subjectNames[j] +
                            " | Marks: " + marks[i][j]);
                    found = true;
                }
            }
        }
        if (!found) System.out.println("No marks above 90 found.");
    }

    // ===================== 5. Marks Below 25 =====================
    static void marksBelow25() {
        System.out.println("\n========== MARKS BELOW 25 ==========");
        boolean found = false;
        for (int i = 0; i < numStudents; i++) {
            for (int j = 0; j < numSubjects; j++) {
                if (marks[i][j] < 25) {
                    System.out.println("Student: " + studentNames[i] +
                            " | Subject: " + subjectNames[j] +
                            " | Marks: " + marks[i][j]);
                    found = true;
                }
            }
        }
        if (!found) System.out.println("No marks below 25 found.");
    }

    // ===================== Helper: Find Student Index =====================
    static int findStudent(String name) {
        for (int i = 0; i < numStudents; i++)
            if (studentNames[i].equalsIgnoreCase(name))
                return i;
        return -1;
    }

    // ===================== Helper: Selection Sort =====================
    static void selectionSort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < arr.length; j++)
                if (arr[j] < arr[minIdx])
                    minIdx = j;
            int temp = arr[minIdx];
            arr[minIdx] = arr[i];
            arr[i] = temp;
        }
    }

    // ===================== Helper: Binary Search =====================
    static int binarySearch(int[] arr, int target) {
        int low = 0, high = arr.length - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (arr[mid] == target) return mid;
            else if (arr[mid] < target) low = mid + 1;
            else high = mid - 1;
        }
        return -1;
    }
}