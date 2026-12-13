import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

// Owns the jobs, customers and technicians. Only this class adds or removes jobs,
// and it never hands out its own lists (it returns copies).
public class RepairShop {
    private final List<RepairJob> jobs = new ArrayList<>();
    private final List<Customer> customers = new ArrayList<>();
    private final List<Technician> technicians = new ArrayList<>();
    private int nextJobNumber = 1;

    // ---------- people ----------

    public void addTechnician(Technician technician) {
        if (technician == null) {
            throw new IllegalArgumentException("Technician is required");
        }
        technicians.add(technician);
    }

    public Customer addCustomer(String name, String phone) {
        Customer customer = new Customer(name, phone);
        customers.add(customer);
        return customer;
    }

    // Returns null when there is no customer with that name
    public Customer findCustomer(String name) {
        if (name == null) {
            return null;
        }
        for (Customer customer : customers) {
            if (customer.getName().equalsIgnoreCase(name.trim())) {
                return customer;
            }
        }
        return null;
    }

    public List<Technician> getTechnicians() { return new ArrayList<>(technicians); }
    public List<Customer> getCustomers() { return new ArrayList<>(customers); }

    // ---------- jobs ----------

    public RepairJob takeIn(Customer customer, Item item, Urgency urgency) {
        RepairJob job = new RepairJob(nextJobNumber, item, customer, urgency);
        jobs.add(job);
        customer.addJob(job);
        nextJobNumber++;
        return job;
    }

    // Returns null when there is no job with that number
    public RepairJob findJob(int jobNumber) {
        for (RepairJob job : jobs) {
            if (job.getJobNumber() == jobNumber) {
                return job;
            }
        }
        return null;
    }

    public List<RepairJob> getJobs() { return new ArrayList<>(jobs); }

    // Gives the job to the technician with the fewest open jobs who is not full.
    // Returns that technician, or null when everybody is full.
    public Technician assignToAvailable(RepairJob job) {
        if (job == null || job.isFinished()) {
            return null;
        }
        Technician best = null;
        for (Technician technician : technicians) {
            if (technician.isFull()) {
                continue;
            }
            if (best == null || technician.getOpenJobs().size() < best.getOpenJobs().size()) {
                best = technician;
            }
        }
        if (best != null) {
            best.addJob(job);
        }
        return best;
    }

    // Assigns or reassigns a job. Returns false when the technician refuses (already full)
    // or the job is missing or already finished.
    public boolean assign(RepairJob job, Technician technician) {
        if (job == null || technician == null || job.isFinished()) {
            return false;
        }
        Technician current = findTechnicianOf(job);
        if (current == technician) {
            return true;
        }
        if (!technician.addJob(job)) {
            return false;
        }
        if (current != null) {
            current.removeJob(job);
        }
        return true;
    }

    // The technician who currently has this job, or null
    public Technician findTechnicianOf(RepairJob job) {
        for (Technician technician : technicians) {
            if (technician.getOpenJobs().contains(job)) {
                return technician;
            }
        }
        return null;
    }

    // Marks a job finished and frees its place with the technician.
    // Returns false when the job does not exist or is already finished.
    public boolean markFinished(int jobNumber) {
        RepairJob job = findJob(jobNumber);
        if (job == null || job.isFinished()) {
            return false;
        }
        Technician technician = findTechnicianOf(job);
        job.markFinished();
        if (technician != null) {
            technician.removeJob(job);
        }
        return true;
    }

    // Returns false when the job does not exist, is not finished, or is already paid.
    public boolean collectAndPay(int jobNumber) {
        RepairJob job = findJob(jobNumber);
        if (job == null || job.isPaid()) {
            return false;
        }
        return job.markPaid();
    }

    // Moves time forward for every job that is not finished
    public void advanceDays(int days) {
        if (days < 0) {
            throw new IllegalArgumentException("Days cannot be negative");
        }
        for (RepairJob job : jobs) {
            if (!job.isFinished()) {
                job.addDays(days);
            }
        }
    }

    // ---------- reports ----------

    public List<RepairJob> lateJobs() {
        List<RepairJob> late = new ArrayList<>();
        for (RepairJob job : jobs) {
            if (job.isLate()) {
                late.add(job);
            }
        }
        return late;
    }

    // Money taken so far for each kind of item (Phone, Laptop, Tablet)
    public Map<String, Double> incomeByItemType() {
        Map<String, Double> income = new TreeMap<>();
        for (RepairJob job : jobs) {
            if (job.isPaid()) {
                String type = job.getItem().getTypeName();
                income.put(type, income.getOrDefault(type, 0.0) + job.getPrice());
            }
        }
        return income;
    }

    // Items that are still in the shop (not yet paid for and collected)
    public List<Item> itemsInShop() {
        List<Item> items = new ArrayList<>();
        for (RepairJob job : jobs) {
            if (!job.isPaid()) {
                items.add(job.getItem());
            }
        }
        return items;
    }

    // Each item works out its own estimate (polymorphism): Phone, Laptop and Tablet differ
    public double totalEstimateOfItemsInShop() {
        double total = 0;
        for (Item item : itemsInShop()) {
            total += item.estimate();
        }
        return total;
    }
}
