// How fast the customer wants the item back. Faster costs more.
public enum Urgency {
    NORMAL("Normal", 1.0, 5),
    EXPRESS("Express", 1.5, 2),
    SAME_DAY("Same day", 2.0, 0);

    private final String label;
    private final double priceFactor;
    private final int days;

    Urgency(String label, double priceFactor, int days) {
        this.label = label;
        this.priceFactor = priceFactor;
        this.days = days;
    }

    public String getLabel() { return label; }

    // The estimate is multiplied by this
    public double getPriceFactor() { return priceFactor; }

    // Days until the item should be ready
    public int getDays() { return days; }

    // Shows "Same day" instead of SAME_DAY in the menu and the job list
    @Override
    public String toString() { return label; }
}
