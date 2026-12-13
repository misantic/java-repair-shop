// Temporary version (see Item.java)
public class Laptop extends Item {
    private static final double BACKUP_FEE = 25;

    public Laptop(String brand, String problem) { super(brand, problem); }

    @Override
    public double estimate() { return 60 + BACKUP_FEE; }
}
