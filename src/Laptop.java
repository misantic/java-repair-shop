// Laptop class. Its data is always backed up before the repair, which adds a fee.
public class Laptop extends Item {
    private static final double BASE_PRICE = 50;
    private static final double BACKUP_FEE = 25;
    private static final double SCREEN_PRICE = 70;

    public Laptop(String brand, String problem) {
        super(brand, problem);
    }

    @Override
    public double estimate() {
        double price = BASE_PRICE + BACKUP_FEE;
        if (problemMentions("screen")) {
            price += SCREEN_PRICE;
        }
        return price;
    }

    @Override
    public String getTypeName() { return "Laptop"; }
}
