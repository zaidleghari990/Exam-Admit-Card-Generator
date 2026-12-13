// Simple data holder for one student's portal record (Encapsulation)
public class StudentRecord {
    private final String name;
    private final double attendance;
    private final boolean feePaid;

    public StudentRecord(String name, double attendance, boolean feePaid) {
        this.name = name;
        this.attendance = attendance;
        this.feePaid = feePaid;
    }

    public String getName() { return name; }
    public double getAttendance() { return attendance; }
    public boolean isFeePaid() { return feePaid; }
}
