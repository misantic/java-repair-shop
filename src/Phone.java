// Phone class. A screen repair costs more on a phone with a bigger screen.
public class Phone extends Item {
    // A phone screen is 3 to 8 inches. Anything bigger is a tablet.
    public static final double MIN_SCREEN_INCHES = 3;
    public static final double MAX_SCREEN_INCHES = 8;

    private static final double BASE_PRICE = 30;
    private static final double SCREEN_PRICE = 40;
    private static final double LARGE_SCREEN_EXTRA = 25;
    private static final double LARGE_SCREEN_INCHES = 6.5;

    // 0 when the screen size was not given (only needed for a screen repair)
    private final double screenInches;

    // For a problem that is not a screen repair, so the screen size is not needed
    public Phone(String brand, String problem) {
        super(brand, problem);
        if (isScreenRepair(problem)) {
            throw new IllegalArgumentException("A screen repair needs the screen size");
        }
        this.screenInches = 0;
    }

    // For a screen repair, where the screen size changes the price
    public Phone(String brand, String problem, double screenInches) {
        super(brand, problem);
        if (screenInches < MIN_SCREEN_INCHES || screenInches > MAX_SCREEN_INCHES) {
            throw new IllegalArgumentException("A phone screen must be between "
                    + MIN_SCREEN_INCHES + " and " + MAX_SCREEN_INCHES + " inches");
        }
        this.screenInches = screenInches;
    }

    public double getScreenInches() { return screenInches; }

    @Override
    public double estimate() {
        double price = BASE_PRICE;
        if (isScreenRepair(getProblem())) {
            price += SCREEN_PRICE;
            if (screenInches >= LARGE_SCREEN_INCHES) {
                price += LARGE_SCREEN_EXTRA;
            }
        }
        return price;
    }

    @Override
    public String getTypeName() { return "Phone"; }
}
