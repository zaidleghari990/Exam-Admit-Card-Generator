import java.util.HashMap;
import java.util.Map;

/*
 * Mock university portal database (fake data for demo).
 * Roll number -> student record. Most students have attendance above 80%.
 */
public class StudentDatabase {
    private final Map<String, StudentRecord> records = new HashMap<>();

    public StudentDatabase() {
        add("2k26/CSM/101", "Ali Raza Memon",        92.5, true);
        add("2k26/CSM/102", "Ayesha Siddiqui",       95.0, true);
        add("2k26/CSM/103", "Bilal Ahmed Shaikh",    88.0, true);
        add("2k26/CSM/104", "Fatima Zehra Soomro",   97.5, true);
        add("2k26/CSM/105", "Hassan Ali Chandio",    84.0, true);
        add("2k26/CSM/106", "Hira Khalid Mughal",    90.0, true);
        add("2k26/CSM/107", "Imran Khan Jatoi",      81.5, true);
        add("2k26/CSM/108", "Kiran Fatima Bhutto",   93.0, true);
        add("2k26/CSM/109", "Muhammad Usman Abro",   86.5, true);
        add("2k26/CSM/110", "Nimra Ghulam Rasool",   89.0, true);
        add("2k26/CSM/111", "Owais Qureshi",         82.0, true);
        add("2k26/CSM/112", "Rabia Naz Mirani",      96.0, true);
        add("2k26/CSM/113", "Sajid Hussain Lashari", 91.0, true);
        add("2k26/CSM/114", "Sana Javed Panhwar",    87.5, true);
        add("2k26/CSM/115", "Shahzaib Ali Kalhoro",  83.0, true);
        add("2k26/CSM/116", "Tooba Anwar Junejo",    94.5, true);
        add("2k26/CSM/117", "Umair Farooq Sheikh",   85.0, true);
        add("2k26/CSM/118", "Waqas Ahmed Rind",      90.5, true);
        add("2k26/CSM/119", "Zainab Bibi Talpur",    98.0, true);
        add("2k26/CSM/120", "Danish Ali Pathan",     80.5, true);
        add("2k26/CSM/121", "Mehwish Sultana Dahri", 88.5, true);
        add("2k26/CSM/122", "Faraz Ahmed Leghari",   92.0, true);
        // Few "problem" records so rejection slip can be demonstrated
        add("2k26/CSM/123", "Adeel Hussain Bughio",  68.0, true);   // short attendance
        add("2k26/CSM/124", "Sumaira Parveen Katpar",91.0, false);  // fee unpaid
        add("2k26/CSM/125", "Kamran Ali Narejo",     71.5, false);  // both problems
        // Project author
        add("2k26/CSM/134", "Zaid Leghari",          89.5, true);
    }

    private void add(String rollNo, String name, double attendance, boolean feePaid) {
        records.put(normalize(rollNo), new StudentRecord(name, attendance, feePaid));
    }

    private String normalize(String rollNo) {
        return rollNo.trim().toLowerCase().replace(" ", "");
    }

    // Returns null if roll number is not found
    public StudentRecord findByRollNo(String rollNo) {
        return records.get(normalize(rollNo));
    }
}
