import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int numStudents = 0;
        while (numStudents <= 0 || numStudents > 100) {
            System.out.print("Enter the number of students: ");
            numStudents = input.nextInt();
            if (numStudents <= 0 || numStudents > 100) {
                System.out.println("Number of students must be between 1 and 100. Please try again.");
            }
        }

        Student[] students = new Student[numStudents];

        for (int i = 0; i < numStudents; i++) {
            boolean found;

            do {
                found = false;

                System.out.println("Enter student id:");
                int id = input.nextInt();

                for (int j = 0; j < i; j++) {
                    if (students[j].getId() == id) {
                        System.out.println("Student ID must be unique. Try again.");
                        found = true;
                        break;
                    }
                }

                if (found == false) {
                    System.out.println("Enter student name:");
                    String name = input.next();

                    double mathGrade, scienceGrade;
                    do {
                        System.out.println("Enter Math Grade:");
                        mathGrade = input.nextDouble();

                        if (mathGrade < 0 || mathGrade > 100) {
                            System.out.println("Invalid grade. Try again.");
                        }

                    } while (mathGrade < 0 || mathGrade > 100);

                    do {
                        System.out.println("Enter Science Grade:");
                        scienceGrade = input.nextDouble();

                        if (scienceGrade < 0 || scienceGrade > 100) {
                            System.out.println("Invalid grade. Try again.");
                        }

                    } while (scienceGrade < 0 || scienceGrade > 100);

                    students[i] = new Student(id, name, mathGrade, scienceGrade);

                    
                }

            } while (found);
        }

int choice = -1;

while (choice != 0) {

    menu();
    choice = input.nextInt();

    if (choice == 1) {
        System.out.println("Number of students: " + Student.getStudentCount());
        for (int i = 0; i < students.length; i++) {
            students[i].displayInfo();
        }
    }
    else if (choice == 2){
        System.out.println("Enter student ID to search:");
        int searchId = input.nextInt();
        boolean found = false;
        for (int i = 0; i < students.length; i++) {
            if (students[i].getId() == searchId) {
                students[i].displayInfo();
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Student not found.");
        }
    }
    else if (choice == 3){
        System.out.println("Enter student ID to update grades:");
        int updateId = input.nextInt();
        boolean found = false;
        for (int i = 0; i < students.length; i++) {
            if (students[i].getId() == updateId) {
                System.out.println("Enter new Math Grade:");
                double mathGrade = input.nextDouble();
                System.out.println("Enter new Science Grade:");
                double scienceGrade = input.nextDouble();
                students[i].setMathGrade(mathGrade);
                students[i].setScienceGrade(scienceGrade);
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Student not found.");
        }
    }
    else if (choice == 4){
        double highAvg = -1;
        Student topStudent = null;
        for (int i = 0; i < students.length; i++) {
            double average = students[i].getAverage();
            if (average > highAvg) {
                highAvg = average;
                topStudent = students[i];
            }
        }
        if (topStudent != null) {
            System.out.println("Student with the highest average:");
            topStudent.displayInfo();
        } else {
            System.out.println("No students found.");
        }
    }
    else if (choice == 5){
        System.out.println("Passed students:");
        boolean found = false;
        for (int i = 0; i < students.length; i++) {
            if (students[i].getAverage() >= 60) {
                students[i].displayInfo();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No students passed.");
        }
    }
    else if (choice == 6){
        int passCount = 0;
        int failCount = 0;
        for (int i = 0; i < students.length; i++) {
            if (students[i].getAverage() >= 60) {
                passCount++;
            } else {
                failCount++;
            }
        }
        System.out.println("Total passed students: " + passCount);
        System.out.println("Total failed students: " + failCount);
    }
    else if (choice == 0) {
        System.out.println("Program ended.");
    }
    else {
        System.out.println("Invalid choice. Try again.");
    }
}

input.close();

        
        input.close();
    }
    public static void menu() {
        System.out.println("\n===== Student Grade Manager =====");
        System.out.println("1. Display all");
        System.out.println("2. Search by ID");
        System.out.println("3. Update grades");
        System.out.println("4. Highest average");
        System.out.println("5. Display passed students");
        System.out.println("6. Pass/fail totals");
        System.out.println("0. Exit");
        System.out.print("Enter your choice: ");
    }
 
}
