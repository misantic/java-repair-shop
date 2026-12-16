// The item that a customer brings in to be repaired.
// Each kind of item (Phone, Laptop, Tablet) works out its own estimate.
public abstract class Item {
    private final String brand;
    private final String problem;

    public Item(String brand, String problem) {
        if (brand == null || brand.isBlank()) {
            throw new IllegalArgumentException("Brand is required");
        }
        if (problem == null || problem.isBlank()) {
            throw new IllegalArgumentException("Problem is required");
        }
        this.brand = brand.trim();
        this.problem = problem.trim();
    }

    public String getBrand() { return brand; }
    public String getProblem() { return problem; }

    // The item type, used for "income by item type": Phone, Laptop or Tablet.
    // Each subclass gives its own name, so renaming a class does not change what is shown.
    public abstract String getTypeName();

    // Returns true if the problem mentions the word, for example "screen" or "battery"
    protected boolean problemMentions(String word) {
        return problem.toLowerCase().contains(word.toLowerCase());
    }

    // True when the problem is about the screen. Phone and Tablet need the screen size
    // for a screen repair, and the console uses this to decide whether to ask for it.
    public static boolean isScreenRepair(String problem) {
        return problem != null && problem.toLowerCase().contains("screen");
    }

    // The repair price before urgency is applied
    public abstract double estimate();

    @Override
    public String toString() {
        return getTypeName() + " " + brand + " (" + problem + ")";
    }
}
