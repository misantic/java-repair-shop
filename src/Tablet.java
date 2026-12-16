// Tablet class. Its case is glued shut, so every repair pays to open and reseal it.
// A screen repair costs more on a tablet with a bigger screen.
public class Tablet extends Item {
    // A tablet screen is bigger than a phone's (above 8 inches), up to 14 inches
    public static final double MAX_SCREEN_INCHES = 14;
    private static final double BASE_PRICE = 45;
    private static final double CASE_FEE = 20;
    private static final double BATTERY_PRICE = 35;
    private static final double SCREEN_PRICE = 60;
    private static final double LARGE_SCREEN_EXTRA = 30;
    private static final double LARGE_SCREEN_INCHES = 11;

    // 0 when the screen size was not given (only needed for a screen repair)
    private final double screenInches;

    // For a problem that is not a screen repair, so the screen size is not needed
    public Tablet(String brand, String problem) {
        super(brand, problem);
        if (isScreenRepair(problem)) {
            throw new IllegalArgumentException("A screen repair needs the screen size");
        }
        this.screenInches = 0;
    }

    // For a screen repair, where the screen size changes the price
    public Tablet(String brand, String problem, double screenInches) {
        super(brand, problem);
        if (!isValidScreenSize(screenInches)) {
            throw new IllegalArgumentException("A tablet screen must be above "
                    + Phone.MAX_SCREEN_INCHES + " and up to " + MAX_SCREEN_INCHES + " inches");
        }
        this.screenInches = screenInches;
    }

    // Above the biggest phone screen, up to the biggest tablet screen
    public static boolean isValidScreenSize(double screenInches) {
        return screenInches > Phone.MAX_SCREEN_INCHES && screenInches <= MAX_SCREEN_INCHES;
    }

    public double getScreenInches() { return screenInches; }

    @Override
    public double estimate() {
        double price = BASE_PRICE + CASE_FEE;
        if (problemMentions("battery")) {
            price += BATTERY_PRICE;
        }
        if (isScreenRepair(getProblem())) {
            price += SCREEN_PRICE;
            if (screenInches >= LARGE_SCREEN_INCHES) {
                price += LARGE_SCREEN_EXTRA;
            }
        }
        return price;
    }

    @Override
    public String getTypeName() { return "Tablet"; }
}
