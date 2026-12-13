// CHILD CLASS 2 - Repeater / Improver Student (Inheritance + Polymorphism)
public class RepeaterCandidate extends ExamCandidate {
    private static final String EXAM_HALL = "Old Campus - Room 102";
    private static final String SEAT_NUMBER = "SEAT-R09";
    private static final String EXAM_TIMING = "02:00 PM to 05:00 PM (Evening)";

    public RepeaterCandidate(String name, String rollNo, double attendance, boolean feePaid) {
        super(name, rollNo, attendance, feePaid);
    }

    @Override
    public void printAdmitCard() {
        if (checkEligibility()) {
            printAdmitCardTemplate("REPEATER EXAM ADMIT CARD (SPECIAL)", "Repeater / Improver",
                    EXAM_HALL, SEAT_NUMBER, EXAM_TIMING, "ELIGIBLE TO SIT IN REPEATER EXAM");
        } else {
            printRejectionSlip("Repeater / Improver");
        }
    }
}
