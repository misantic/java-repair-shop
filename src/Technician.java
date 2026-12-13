import java.util.ArrayList;
import java.util.List;

// Temporary version (see Item.java)
public class Technician {
    public static final int MAX_OPEN_JOBS = 5;

    private final String name;
    private final List<RepairJob> openJobs = new ArrayList<>();

    public Technician(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name is required");
        }
        this.name = name.trim();
    }

    public String getName() { return name; }

    // A copy, so nobody outside can change the real list
    public List<RepairJob> getOpenJobs() { return new ArrayList<>(openJobs); }

    public boolean isFull() { return openJobs.size() >= MAX_OPEN_JOBS; }

    // Refuses (returns false) when the technician already has five open jobs
    public boolean addJob(RepairJob job) {
        if (job == null) {
            throw new IllegalArgumentException("Job is required");
        }
        if (isFull()) {
            return false;
        }
        openJobs.add(job);
        return true;
    }

    public boolean removeJob(RepairJob job) { return openJobs.remove(job); }
}
