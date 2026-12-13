// Tablet class. Its case is glued shut, so every repair pays to open and reseal it.
public class Tablet extends Item {
    private static final double BASE_PRICE = 45;
    private static final double CASE_FEE = 20;
    private static final double BATTERY_PRICE = 35;

    public Tablet(String brand, String problem) {
        super(brand, problem);
    }

    @Override
    public double estimate() {
        double price = BASE_PRICE + CASE_FEE;
        if (problemMentions("battery")) {
            price += BATTERY_PRICE;
        }
        return price;
    }

    @Override
    public String getTypeName() { return "Tablet"; }
}
