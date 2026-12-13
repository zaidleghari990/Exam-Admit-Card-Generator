/*
 * Project   : University Exam Admit Card Generator (Java OOP)
 * Author    : Zaid Leghari
 * Roll No   : 134/CSM 2026
 * Concepts  : Abstraction, Encapsulation, Inheritance, Polymorphism
 */

// BASE CLASS (Abstraction + Encapsulation)
public abstract class ExamCandidate {
    private final String name;
    private final String rollNo;
    private final double attendancePercentage;
    private final boolean feePaid;

    public ExamCandidate(String name, String rollNo, double attendance, boolean feePaid) {
        this.name = name;
        this.rollNo = rollNo;
        this.attendancePercentage = attendance;
        this.feePaid = feePaid;
    }

    public String getName() { return name; }
    public String getRollNo() { return rollNo; }
    public double getAttendance() { return attendancePercentage; }
    public boolean isFeePaid() { return feePaid; }

    public boolean checkEligibility() {
        return attendancePercentage >= 75.0 && feePaid;
    }

    protected void printAdmitCardTemplate(String headerTitle, String candidateLabel,
                                          String examHall, String seatNumber,
                                          String examTiming, String statusMessage) {
        System.out.println("\n==========================================");
        System.out.println("   " + headerTitle);
        System.out.println("==========================================");
        System.out.println("Student Name : " + getName());
        System.out.println("Roll Number  : " + getRollNo());
        System.out.println("Candidate    : " + candidateLabel);
        System.out.println("Attendance   : " + getAttendance() + "% (Satisfactory)");
        System.out.println("Fee Status   : Cleared");
        System.out.println("------------------------------------------");
        System.out.println("Allotted Hall: " + examHall);
        System.out.println("Seat Number  : " + seatNumber);
        System.out.println("Exam Timing  : " + examTiming);
        System.out.println("==========================================");
        System.out.println("STATUS: " + statusMessage + " [OK]");
        System.out.println("==========================================");
        System.out.println("Developed by Zaid Leghari | 134/CSM 2026");
    }

    protected void printRejectionSlip(String candidateType) {
        System.out.println("\n==========================================");
        System.out.println("      EXAM ELIGIBILITY REJECTED [X]       ");
        System.out.println("==========================================");
        System.out.println("Student Name : " + getName());
        System.out.println("Roll Number  : " + getRollNo());
        System.out.println("Candidate    : " + candidateType);
        if (getAttendance() < 75.0) {
            System.out.println("Reason       : Short Attendance (" + getAttendance() + "%). Minimum 75% required!");
        }
        if (!isFeePaid()) {
            System.out.println("Reason       : Semester Tuition Fee is UNPAID!");
        }
        System.out.println("Action       : Please visit Accounts / HOD Office.");
        System.out.println("==========================================");
        System.out.println("Developed by Zaid Leghari | 134/CSM 2026");
    }

    public abstract void printAdmitCard();
}
