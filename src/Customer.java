import java.util.ArrayList;
import java.util.List;

// Customer class. Keeps their contact details and the jobs they have brought in.
public class Customer {
    private final String name;
    private final String phone;
    private final List<RepairJob> jobs = new ArrayList<>();

    public Customer(String name, String phone) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name is required");
        }
        if (phone == null || !phone.trim().matches("\\+?[0-9 ]{6,15}")) {
            throw new IllegalArgumentException("Phone must be 6 to 15 digits, for example 0691234567");
        }
        this.name = name.trim();
        this.phone = phone.trim();
    }

    public String getName() { return name; }
    public String getPhone() { return phone; }

    // A copy, so nobody outside can change the real list
    public List<RepairJob> getJobs() { return new ArrayList<>(jobs); }

    public void addJob(RepairJob job) {
        if (job == null) {
            throw new IllegalArgumentException("Job is required");
        }
        jobs.add(job);
    }

    @Override
    public String toString() {
        return name + " (" + phone + ")";
    }
}
