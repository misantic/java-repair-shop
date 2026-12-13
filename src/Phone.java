// Phone class. A screen repair costs more on a phone with a bigger screen.
public class Phone extends Item {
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
        if (screenInches < 3 || screenInches > 8) {
            throw new IllegalArgumentException("Screen size must be between 3 and 8 inches");
        }
        this.screenInches = screenInches;
    }

    // True when the problem is about the screen. The console uses this to decide
    // whether to ask for the screen size.
    public static boolean isScreenRepair(String problem) {
        return problem != null && problem.toLowerCase().contains("screen");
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
