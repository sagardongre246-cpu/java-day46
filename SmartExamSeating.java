import java.util.*;

class Student {
    String name;
    int riskScore; // Higher = more cheating risk

    public Student(String name) {
        this.name = name;
        this.riskScore = new Random().nextInt(100);
    }

    @Override
    public String toString() {
        return name + "(Risk:" + riskScore + ")";
    }
}

public class SmartExamSeating {

    static void arrangeSeating(List<Student> students, int rows, int cols) {
        if (students.size() > rows * cols) {
            System.out.println("Not enough seats!");
            return;
        }

        // Sort students by risk (high risk first)
        students.sort((a, b) -> b.riskScore - a.riskScore);

        Student[][] hall = new Student[rows][cols];
        int index = 0;

        // Place high-risk students in alternate positions first
        for (int i = 0; i < rows && index < students.size(); i++) {
            for (int j = (i % 2); j < cols && index < students.size(); j += 2) {
                hall[i][j] = students.get(index++);
            }
        }

        // Fill remaining seats
        for (int i = 0; i < rows && index < students.size(); i++) {
            for (int j = 0; j < cols && index < students.size(); j++) {
                if (hall[i][j] == null) {
                    hall[i][j] = students.get(index++);
                }
            }
        }

        printHall(hall);
    }

    static void printHall(Student[][] hall) {
        System.out.println("\n📍 Smart Seating Arrangement:\n");
        for (Student[] row : hall) {
            for (Student s : row) {
                if (s != null)
                    System.out.print(String.format("%-20s", s));
                else
                    System.out.print(String.format("%-20s", "[Empty]"));
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();

        List<Student> students = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            System.out.print("Enter student name: ");
            students.add(new Student(sc.nextLine()));
        }

        System.out.print("Enter number of rows: ");
        int rows = sc.nextInt();

        System.out.print("Enter number of columns: ");
        int cols = sc.nextInt();

        arrangeSeating(students, rows, cols);
    }
}