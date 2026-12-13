// Temporary version (see Item.java)
public class Tablet extends Item {
    private static final double CASE_FEE = 20;

    public Tablet(String brand, String problem) { super(brand, problem); }

    @Override
    public double estimate() { return 50 + CASE_FEE; }
}
