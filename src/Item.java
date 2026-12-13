// Temporary version written by Vojsava so work could continue.
// Ilajda: replace the bodies with yours, but keep the same method names.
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

    // Used for "income by item type" (Phone, Laptop, Tablet)
    public String getTypeName() { return getClass().getSimpleName(); }

    // Base repair estimate, before urgency is applied
    public abstract double estimate();
}
