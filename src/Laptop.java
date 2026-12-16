// Laptop class. The customer can ask for their data to be backed up first, which adds a fee.
public class Laptop extends Item {
    private static final double BASE_PRICE = 50;
    private static final double BACKUP_FEE = 25;
    private static final double SCREEN_PRICE = 70;

    private final boolean backup;

    // Without a data backup
    public Laptop(String brand, String problem) {
        this(brand, problem, false);
    }

    // backup is true when the customer wants their data backed up before the repair
    public Laptop(String brand, String problem, boolean backup) {
        super(brand, problem);
        this.backup = backup;
    }

    public boolean hasBackup() { return backup; }

    @Override
    public double estimate() {
        double price = BASE_PRICE;
        if (backup) {
            price += BACKUP_FEE;
        }
        if (problemMentions("screen")) {
            price += SCREEN_PRICE;
        }
        return price;
    }

    @Override
    public String getTypeName() { return "Laptop"; }
}
