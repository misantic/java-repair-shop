// Temporary version (see Item.java)
public enum Urgency {
    NORMAL(1.0, 5),
    EXPRESS(1.5, 2),
    SAME_DAY(2.0, 0);

    private final double priceFactor;
    private final int days;

    Urgency(double priceFactor, int days) {
        this.priceFactor = priceFactor;
        this.days = days;
    }

    public double getPriceFactor() { return priceFactor; }
    public int getDays() { return days; }
}
