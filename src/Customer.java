import java.util.ArrayList;
import java.util.List;

// Temporary version (see Item.java)
public class Customer {
    private final String name;
    private final String phone;
    private final List<RepairJob> jobs = new ArrayList<>();

    public Customer(String name, String phone) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name is required");
        }
        if (phone == null || phone.isBlank()) {
            throw new IllegalArgumentException("Phone is required");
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
}
