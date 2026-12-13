import java.util.Scanner;

/*
 * Entry point of the project.
 * Author : Zaid Leghari | 134/CSM 2026
 */
public class Main {

    private static String readNonEmptyString(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();
            if (!input.isEmpty()) return input;
            System.out.println("Input cannot be empty. Please try again.");
        }
    }

    private static int readChoice(Scanner sc, String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            try {
                int choice = Integer.parseInt(line);
                if (choice >= min && choice <= max) return choice;
                System.out.println("Please enter a choice between " + min + " and " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
            }
        }
    }

    public static void main(String[] args) {
        StudentDatabase db = new StudentDatabase();

        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("==========================================");
            System.out.println(" UNIVERSITY EXAM ADMIT CARD GENERATOR     ");
            System.out.println(" By Zaid Leghari | 134/CSM 2026           ");
            System.out.println("==========================================");

            StudentRecord record = null;
            String rollNo = "";
            while (record == null) {
                rollNo = readNonEmptyString(sc, "Enter Roll Number (e.g. 2k26/CSM/101): ");
                System.out.println("Fetching record from university portal...");
                record = db.findByRollNo(rollNo);
                if (record == null) {
                    System.out.println("No record found for roll number '" + rollNo + "'. Please try again.");
                }
            }

            System.out.println("Record found!");
            System.out.println("Student Name : " + record.getName());
            System.out.println("Attendance   : " + record.getAttendance() + "%");
            System.out.println("Fee Status   : " + (record.isFeePaid() ? "Paid" : "UNPAID"));

            System.out.println("\nSelect Candidate Category:");
            System.out.println("1. Regular Student");
            System.out.println("2. Repeater / Improver");
            int cat = readChoice(sc, "Enter Choice (1-2): ", 1, 2);

            ExamCandidate candidate = (cat == 1)
                    ? new RegularCandidate(record.getName(), rollNo.toUpperCase(), record.getAttendance(), record.isFeePaid())
                    : new RepeaterCandidate(record.getName(), rollNo.toUpperCase(), record.getAttendance(), record.isFeePaid());

            candidate.printAdmitCard();
        }
    }
}
