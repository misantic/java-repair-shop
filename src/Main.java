public class Main {
    public static void main(String[] args) {
        RepairShop shop = new RepairShop();
        loadSampleData(shop);
        new RepairConsole(shop).run();
    }

    // Sample data so there is something to show straight away
    private static void loadSampleData(RepairShop shop) {
        shop.addTechnician(new Technician("Arben"));
        shop.addTechnician(new Technician("Elira"));

        Customer ada = shop.addCustomer("Ada Lovelace", "0691110001");
        Customer alan = shop.addCustomer("Alan Turing", "0692220002");
        Customer grace = shop.addCustomer("Grace Hopper", "0693330003");

        RepairJob one = shop.takeIn(ada, new Phone("Samsung", "cracked screen", 6.7), Urgency.EXPRESS);
        RepairJob two = shop.takeIn(alan, new Laptop("Lenovo", "will not boot", true), Urgency.NORMAL);
        RepairJob three = shop.takeIn(grace, new Tablet("iPad", "battery drains fast"), Urgency.SAME_DAY);
        RepairJob four = shop.takeIn(ada, new Phone("Xiaomi", "no sound"), Urgency.NORMAL);

        shop.assignToAvailable(one);
        shop.assignToAvailable(two);
        shop.assignToAvailable(three);
        shop.assignToAvailable(four);

        shop.advanceDays(3);
    }
}
