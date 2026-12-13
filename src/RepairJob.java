// Vojsava's class.
public class RepairJob {
    private final int jobNumber;
    private final Item item;
    private final Customer customer;
    private final Urgency urgency;
    private final double price;
    private int daysInShop = 0;
    private boolean finished = false;
    private boolean paid = false;

    public RepairJob(int jobNumber, Item item, Customer customer, Urgency urgency) {
        if (jobNumber <= 0) {
            throw new IllegalArgumentException("Job number must be positive");
        }
        if (item == null || customer == null || urgency == null) {
            throw new IllegalArgumentException("Item, customer and urgency are required");
        }
        this.jobNumber = jobNumber;
        this.item = item;
        this.customer = customer;
        this.urgency = urgency;
        this.price = item.estimate() * urgency.getPriceFactor();
    }

    public int getJobNumber() { return jobNumber; }
    public Item getItem() { return item; }
    public Customer getCustomer() { return customer; }
    public Urgency getUrgency() { return urgency; }
    public double getPrice() { return price; }
    public int getDaysInShop() { return daysInShop; }
    public boolean isFinished() { return finished; }
    public boolean isPaid() { return paid; }

    public void addDays(int days) {
        if (days < 0) {
            throw new IllegalArgumentException("Days cannot be negative");
        }
        daysInShop += days;
    }

    public void markFinished() { finished = true; }

    // Refuses (returns false) if the job is not finished yet
    public boolean markPaid() {
        if (!finished) {
            return false;
        }
        paid = true;
        return true;
    }

    // Late = not finished and in the shop longer than its urgency allows
    public boolean isLate() { return !finished && daysInShop > urgency.getDays(); }

    // Two jobs are the same job when they have the same job number
    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof RepairJob)) return false;
        return jobNumber == ((RepairJob) other).jobNumber;
    }

    @Override
    public int hashCode() { return Integer.hashCode(jobNumber); }

    @Override
    public String toString() {
        return "#" + jobNumber + " " + item.getTypeName() + " " + item.getBrand()
                + " (" + item.getProblem() + "), " + customer.getName() + ", " + urgency
                + ", " + String.format("%.2f", price)
                + (finished ? ", finished" : ", open") + (paid ? ", paid" : "");
    }
}
