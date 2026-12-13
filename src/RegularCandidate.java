// CHILD CLASS 1 - Regular Student (Inheritance + Polymorphism)
public class RegularCandidate extends ExamCandidate {
    private static final String EXAM_HALL = "Auditorium - Hall A";
    private static final String SEAT_NUMBER = "SEAT-24";
    private static final String EXAM_TIMING = "09:30 AM to 12:30 PM";

    public RegularCandidate(String name, String rollNo, double attendance, boolean feePaid) {
        super(name, rollNo, attendance, feePaid);
    }

    @Override
    public void printAdmitCard() {
        if (checkEligibility()) {
            printAdmitCardTemplate("UNIVERSITY OFFICIAL EXAM ADMIT CARD", "Regular Student",
                    EXAM_HALL, SEAT_NUMBER, EXAM_TIMING, "ELIGIBLE TO SIT IN FINAL EXAM");
        } else {
            printRejectionSlip("Regular Student");
        }
    }
}
