// Temporary version (see Item.java)
public class Phone extends Item {
    public Phone(String brand, String problem) { super(brand, problem); }

    @Override
    public double estimate() {
        double price = 40;
        if (getProblem().toLowerCase().contains("screen")) {
            price += 30;
        }
        return price;
    }
}
